// commands/CommandConfig.kt
package com.devhub.commands

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CommandConfig(
    val commands: List<Command>
)

@Serializable
data class Command(
    val id: String,
    val name: String,
    val description: String,
    val icon: String = "terminal",
    val type: CommandType = CommandType.SIMPLE,
    val cmd: String? = null,           // for SIMPLE type
    val steps: List<WorkflowStep> = emptyList(), // for WORKFLOW type
    @SerialName("pre_checks")
    val preChecks: List<PreCheck> = emptyList(),
    val category: String = "general",
    val dangerous: Boolean = false
)

@Serializable
data class WorkflowStep(
    val id: String,
    val name: String,
    val cmd: String,
    @SerialName("on_failure")
    val onFailure: FailureAction = FailureAction.ABORT,
    @SerialName("wait_ms")
    val waitMs: Long = 0L
)

@Serializable
data class PreCheck(
    val type: PreCheckType,
    val target: String,            // e.g. process name, file path
    val description: String
)

@Serializable
enum class CommandType { SIMPLE, WORKFLOW }

@Serializable
enum class PreCheckType { PROCESS_RUNNING, PROCESS_NOT_RUNNING, FILE_EXISTS, PORT_OPEN }

@Serializable
enum class FailureAction { ABORT, CONTINUE, RETRY }