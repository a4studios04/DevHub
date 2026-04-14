package com.devhub.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devhub.commands.Command
import com.devhub.state.ProcessState
import com.devhub.state.ProcessStatus

@Composable
fun CommandPalette(
    commands: List<Command>,
    processes: Map<String, ProcessState>,
    onExecute: (Command) -> Unit,
    onStop: (String) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(commands, key = { it.id }) { cmd ->
            val status = processes[cmd.id]?.status ?: ProcessStatus.IDLE
            CommandCard(
                command = cmd,
                status = status,
                onExecute = { onExecute(cmd) },
                onStop = { onStop(cmd.id) }
            )
        }
    }
}

@Composable
fun CommandCard(
    command: Command,
    status: ProcessStatus,
    onExecute: () -> Unit,
    onStop: () -> Unit
) {
    val isRunning = status == ProcessStatus.RUNNING
    val isStarting = status == ProcessStatus.STARTING

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = command.name, style = MaterialTheme.typography.titleSmall)
            Text(
                text = command.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusChip(status)
                Spacer(Modifier.weight(1f))
                if (isRunning) {
                    IconButton(
                        onClick = onStop,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Stop",
                            modifier = Modifier.size(16.dp)
                        )
                    }
                } else {
                    Button(
                        onClick = onExecute,
                        enabled = !isStarting,
                        modifier = Modifier.height(32.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp)
                    ) {
                        Text(if (isStarting) "..." else "Run")
                    }
                }
            }
        }
    }
}

@Composable
fun StatusChip(status: ProcessStatus) {
    val (label, color) = when (status) {
        ProcessStatus.RUNNING  -> "Running"  to MaterialTheme.colorScheme.primary
        ProcessStatus.STARTING -> "Starting" to MaterialTheme.colorScheme.secondary
        ProcessStatus.ERROR    -> "Error"    to MaterialTheme.colorScheme.error
        ProcessStatus.STOPPING -> "Stopping" to MaterialTheme.colorScheme.outline
        ProcessStatus.IDLE     -> "Idle"     to MaterialTheme.colorScheme.outlineVariant
    }
    SuggestionChip(
        onClick = {},
        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
        colors = SuggestionChipDefaults.suggestionChipColors(labelColor = color)
    )
}