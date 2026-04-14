// state/StateManager.kt
package com.devhub.state

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

data class ProcessState(
    val id: String,
    val name: String,
    val status: ProcessStatus,
    val startedAt: Long = 0L,
    val pid: String? = null
)

enum class ProcessStatus { IDLE, STARTING, RUNNING, STOPPING, ERROR }

@Singleton
class StateManager @Inject constructor() {

    private val _processes = MutableStateFlow<Map<String, ProcessState>>(emptyMap())
    val processes: StateFlow<Map<String, ProcessState>> = _processes.asStateFlow()

    fun markStarting(id: String, name: String) = update(id) {
        ProcessState(id, name, ProcessStatus.STARTING, System.currentTimeMillis())
    }

    fun markRunning(id: String, pid: String? = null) = update(id) { existing ->
        existing?.copy(status = ProcessStatus.RUNNING, pid = pid)
            ?: ProcessState(id, id, ProcessStatus.RUNNING, System.currentTimeMillis(), pid)
    }

    fun markStopped(id: String) = update(id) { existing ->
        existing?.copy(status = ProcessStatus.IDLE, pid = null)
    }

    fun markError(id: String) = update(id) { existing ->
        existing?.copy(status = ProcessStatus.ERROR)
    }

    fun isRunning(id: String): Boolean =
        _processes.value[id]?.status == ProcessStatus.RUNNING

    fun getStatus(id: String): ProcessStatus =
        _processes.value[id]?.status ?: ProcessStatus.IDLE

    fun clear(id: String) {
        _processes.value = _processes.value.toMutableMap().also { it.remove(id) }
    }

    private fun update(id: String, transform: (ProcessState?) -> ProcessState?) {
        val current = _processes.value.toMutableMap()
        val next = transform(current[id])
        if (next != null) current[id] = next else current.remove(id)
        _processes.value = current
    }
}