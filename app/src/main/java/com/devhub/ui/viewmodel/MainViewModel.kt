package com.devhub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devhub.commands.Command
import com.devhub.commands.CommandManager
import com.devhub.commands.CommandResolveResult
import com.devhub.execution.ExecutionManager
import com.devhub.output.LogLine
import com.devhub.output.OutputManager
import com.devhub.state.ProcessState
import com.devhub.state.StateManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val commandManager: CommandManager,
    private val executionManager: ExecutionManager,
    private val stateManager: StateManager,
    private val outputManager: OutputManager
) : ViewModel() {

    val commands: List<Command> = commandManager.getAllCommands()

    val processes: StateFlow<Map<String, ProcessState>> = stateManager.processes
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyMap())

    private val _logs = MutableStateFlow<List<LogLine>>(emptyList())
    val logs: StateFlow<List<LogLine>> = _logs

    init {
        viewModelScope.launch {
            outputManager.logs.collect { line ->
                _logs.value = (_logs.value + line).takeLast(500)
            }
        }
    }

    fun execute(command: Command) {
        viewModelScope.launch {
            when (val result = commandManager.resolve(command.id)) {
                is CommandResolveResult.Success ->
                    executionManager.execute(result.command)
                is CommandResolveResult.PreCheckFailed ->
                    outputManager.warn("Pre-check failed: ${result.reason}")
                is CommandResolveResult.NotFound ->
                    outputManager.error("Command not found: ${result.id}")
            }
        }
    }

    fun stop(commandId: String) = executionManager.stop(commandId)

    fun clearLogs() {
        _logs.value = emptyList()
    }
}