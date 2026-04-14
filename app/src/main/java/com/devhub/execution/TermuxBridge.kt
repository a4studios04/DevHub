// execution/TermuxBridge.kt
package com.devhub.execution

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import com.devhub.output.OutputManager
import javax.inject.Inject
import javax.inject.Singleton
import dagger.hilt.android.qualifiers.ApplicationContext

private const val TERMUX_SERVICE = "com.termux.app.RunCommandService"
private const val ACTION_RUN = "com.termux.RUN_COMMAND"
private const val EXTRA_CMD = "com.termux.RUN_COMMAND_PATH"
private const val EXTRA_ARGS = "com.termux.RUN_COMMAND_ARGUMENTS"
private const val EXTRA_WORKDIR = "com.termux.RUN_COMMAND_WORKDIR"
private const val EXTRA_BACKGROUND = "com.termux.RUN_COMMAND_BACKGROUND"
private const val EXTRA_SESSION_ACTION = "com.termux.RUN_COMMAND_SESSION_ACTION"
private const val EXTRA_RESULT_BUNDLE = "com.termux.RUN_COMMAND_RESULT_BUNDLE"

@Singleton
class TermuxBridge @Inject constructor(
    @ApplicationContext private val context: Context,
    private val outputManager: OutputManager
) {

    /**
     * Executes a shell command in Termux.
     *
     * @param command  Full shell command string, e.g. "python /data/server.py"
     * @param workdir  Working directory inside Termux home, default is "~"
     * @param background  true = no Termux terminal session opened
     * @param resultKey  Unique key used to match the broadcast result callback
     */
    fun execute(
        command: String,
        workdir: String = "/data/data/com.termux/files/home",
        background: Boolean = true,
        resultKey: String? = null
    ) {
        // Split "python /data/server.py --port 8080" into executable + args array
        val parts = command.trim().split("\\s+".toRegex())
        val executable = resolveExecutable(parts.first())
        val args = parts.drop(1).toTypedArray()

        val intent = Intent(ACTION_RUN).apply {
            setClassName("com.termux", TERMUX_SERVICE)
            putExtra(EXTRA_CMD, executable)
            putExtra(EXTRA_ARGS, args)
            putExtra(EXTRA_WORKDIR, workdir)
            putExtra(EXTRA_BACKGROUND, background)
            // Session action 0 = open new session, 1 = switch to existing
            putExtra(EXTRA_SESSION_ACTION, "0")
            if (resultKey != null) {
                putExtra(EXTRA_RESULT_BUNDLE, true)
                // Termux will broadcast result to our receiver
            }
        }

        try {
            context.startForegroundService(intent)
            outputManager.debug("→ Termux: $command", source = "TermuxBridge")
        } catch (e: Exception) {
            outputManager.error("Failed to reach Termux: ${e.message}", source = "TermuxBridge")
        }
    }

    /**
     * Convenience: run a one-shot command and capture output via broadcast.
     * The TermuxOutputReceiver must be registered before calling this.
     */
    fun runAndCapture(command: String, resultKey: String) {
        execute(command = command, background = true, resultKey = resultKey)
    }

    /** Map bare command names to their Termux-home binary path */
    private fun resolveExecutable(cmd: String): String {
        val termuxBin = "/data/data/com.termux/files/usr/bin"
        return when (cmd) {
            "python", "python3" -> "$termuxBin/python3"
            "pip", "pip3"       -> "$termuxBin/pip3"
            "yt-dlp"            -> "$termuxBin/yt-dlp"
            "bash", "sh"        -> "$termuxBin/bash"
            "node"              -> "$termuxBin/node"
            else                -> if (cmd.startsWith("/")) cmd else "$termuxBin/$cmd"
        }
    }
}