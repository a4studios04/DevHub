// execution/TermuxOutputReceiver.kt
package com.devhub.execution

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.devhub.output.OutputManager

private const val TERMUX_RESULT_ACTION = "com.termux.RUN_COMMAND_RESULT"

class TermuxOutputReceiver(
    private val outputManager: OutputManager,
    private val onResult: (exitCode: Int, stdout: String, stderr: String) -> Unit = { _, _, _ -> }
) : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != TERMUX_RESULT_ACTION) return

        val bundle = intent.getBundleExtra("resultBundle") ?: return
        val exitCode = bundle.getInt("exitCode", -1)
        val stdout   = bundle.getString("stdout", "").orEmpty()
        val stderr   = bundle.getString("stderr", "").orEmpty()

        if (stdout.isNotBlank()) outputManager.parseAndEmit(stdout, source = "stdout")
        if (stderr.isNotBlank()) outputManager.parseAndEmit(stderr, source = "stderr")

        onResult(exitCode, stdout, stderr)
    }
}