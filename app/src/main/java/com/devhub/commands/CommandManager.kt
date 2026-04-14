// commands/CommandManager.kt
package com.devhub.commands

import android.content.Context
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

sealed class CommandResolveResult {
    data class Success(val command: Command) : CommandResolveResult()
    data class NotFound(val id: String) : CommandResolveResult()
    data class PreCheckFailed(val check: PreCheck, val reason: String) : CommandResolveResult()
}

@Singleton
class CommandManager @Inject constructor(
    private val repository: CommandRepository,
    private val stateManager: com.devhub.state.StateManager
) {
    private val json = Json { ignoreUnknownKeys = true }

    fun getAllCommands(): List<Command> = repository.getAll()

    fun getByCategory(category: String): List<Command> =
        repository.getAll().filter { it.category == category }

    suspend fun resolve(commandId: String): CommandResolveResult {
        val command = repository.findById(commandId)
            ?: return CommandResolveResult.NotFound(commandId)

        // Run pre-checks in order; fail fast
        for (check in command.preChecks) {
            val result = evaluatePreCheck(check)
            if (!result.passed) {
                return CommandResolveResult.PreCheckFailed(check, result.reason)
            }
        }

        return CommandResolveResult.Success(command)
    }

    private fun evaluatePreCheck(check: PreCheck): CheckResult {
        return when (check.type) {
            PreCheckType.PROCESS_RUNNING -> {
                val running = stateManager.isRunning(check.target)
                CheckResult(running, if (!running) "${check.target} is not running" else "")
            }
            PreCheckType.PROCESS_NOT_RUNNING -> {
                val running = stateManager.isRunning(check.target)
                CheckResult(!running, if (running) "${check.target} is already running" else "")
            }
            PreCheckType.FILE_EXISTS -> {
                val exists = java.io.File(check.target).exists()
                CheckResult(exists, if (!exists) "File not found: ${check.target}" else "")
            }
            PreCheckType.PORT_OPEN -> {
                // Lightweight socket probe (non-blocking, 200ms timeout)
                val open = try {
                    java.net.Socket().use { s ->
                        s.connect(
                            java.net.InetSocketAddress("127.0.0.1", check.target.toInt()),
                            200
                        )
                        true
                    }
                } catch (e: Exception) { false }
                CheckResult(open, if (!open) "Port ${check.target} not open" else "")
            }
        }
    }

    private data class CheckResult(val passed: Boolean, val reason: String)
}