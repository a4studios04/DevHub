// output/OutputManager.kt
package com.devhub.output

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

data class LogLine(
    val text: String,
    val level: LogLevel,
    val timestamp: String,
    val source: String = "system"
)

enum class LogLevel { INFO, SUCCESS, WARNING, ERROR, DEBUG }

@Singleton
class OutputManager @Inject constructor() {

    private val _logs = MutableSharedFlow<LogLine>(
        replay = 200,          // keep last 200 lines for late subscribers
        extraBufferCapacity = 64
    )
    val logs: SharedFlow<LogLine> = _logs.asSharedFlow()

    private val sdf = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    fun emit(text: String, level: LogLevel = LogLevel.INFO, source: String = "system") {
        val line = LogLine(
            text = text,
            level = level,
            timestamp = sdf.format(Date()),
            source = source
        )
        _logs.tryEmit(line)
    }

    fun info(text: String, source: String = "system") = emit(text, LogLevel.INFO, source)
    fun success(text: String, source: String = "system") = emit(text, LogLevel.SUCCESS, source)
    fun warn(text: String, source: String = "system") = emit(text, LogLevel.WARNING, source)
    fun error(text: String, source: String = "system") = emit(text, LogLevel.ERROR, source)
    fun debug(text: String, source: String = "system") = emit(text, LogLevel.DEBUG, source)

    /** Parse raw Termux output and auto-classify lines */
    fun parseAndEmit(raw: String, source: String) {
        raw.lines()
            .filter { it.isNotBlank() }
            .forEach { line ->
                val level = when {
                    line.contains("error", ignoreCase = true)   -> LogLevel.ERROR
                    line.contains("warn",  ignoreCase = true)   -> LogLevel.WARNING
                    line.startsWith("+ ")                       -> LogLevel.DEBUG
                    line.contains("success", ignoreCase = true) -> LogLevel.SUCCESS
                    else                                         -> LogLevel.INFO
                }
                emit(line.trim(), level, source)
            }
    }
}