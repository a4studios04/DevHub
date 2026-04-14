// execution/ExecutionManager.kt
package com.devhub.execution

import com.devhub.commands.Command
import com.devhub.commands.CommandType
import com.devhub.commands.FailureAction
import com.devhub.commands.WorkflowStep
import com.devhub.output.OutputManager
import com.devhub.state.ProcessStatus
import com.devhub.state.StateManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExecutionManager @Inject constructor(
    private val termuxBridge: TermuxBridge,
    private val stateManager: StateManager,
    private val outputManager: OutputManager
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun execute(command: Command) {
        // Deduplication: never launch the same process twice
        if (stateManager.isRunning(command.id)) {
            outputManager.warn("⚠ ${command.name} is already running", source = "ExecutionManager")
            return
        }

        when (command.type) {
            CommandType.SIMPLE   -> executeSimple(command)
            CommandType.WORKFLOW -> executeWorkflow(command)
        }
    }

    fun stop(commandId: String) {
        stateManager.markStopped(commandId)
        outputManager.info("■ Stopped: $commandId", source = "ExecutionManager")
        // Send SIGTERM to the process via Termux
        termuxBridge.execute("kill \$(pgrep -f $commandId) 2>/dev/null || true")
    }

    private fun executeSimple(command: Command) {
        val cmd = command.cmd ?: run {
            outputManager.error("No cmd defined for ${command.id}", source = "ExecutionManager")
            return
        }

        stateManager.markStarting(command.id, command.name)
        outputManager.info("▶ ${command.name}", source = "ExecutionManager")

        scope.launch {
            try {
                termuxBridge.execute(cmd)
                stateManager.markRunning(command.id)
            } catch (e: Exception) {
                stateManager.markError(command.id)
                outputManager.error("✗ ${command.name}: ${e.message}", source = "ExecutionManager")
            }
        }
    }

    private fun executeWorkflow(command: Command) {
        stateManager.markStarting(command.id, command.name)
        outputManager.info("▶ Workflow: ${command.name} (${command.steps.size} steps)", "ExecutionManager")

        scope.launch {
            for ((index, step) in command.steps.withIndex()) {
                val stepLabel = "[${index + 1}/${command.steps.size}] ${step.name}"
                outputManager.info("  $stepLabel", source = command.id)

                val result = runStep(step, command.id)

                if (result.isFailure) {
                    when (step.onFailure) {
                        FailureAction.ABORT -> {
                            outputManager.error("  ✗ $stepLabel — aborting workflow", source = command.id)
                            stateManager.markError(command.id)
                            return@launch
                        }
                        FailureAction.CONTINUE ->
                            outputManager.warn("  ⚠ $stepLabel failed, continuing", source = command.id)
                        FailureAction.RETRY -> {
                            outputManager.warn("  ↺ Retrying $stepLabel", source = command.id)
                            runStep(step, command.id)  // Single retry
                        }
                    }
                } else {
                    outputManager.success("  ✓ $stepLabel", source = command.id)
                }

                if (step.waitMs > 0) delay(step.waitMs)
            }

            stateManager.markRunning(command.id)
            outputManager.success("✓ Workflow complete: ${command.name}", "ExecutionManager")
        }
    }

    private suspend fun runStep(step: WorkflowStep, source: String): Result<Unit> {
        return try {
            termuxBridge.execute(step.cmd)
            Result.success(Unit)
        } catch (e: Exception) {
            outputManager.error("Step error: ${e.message}", source = source)
            Result.failure(e)
        }
    }
}