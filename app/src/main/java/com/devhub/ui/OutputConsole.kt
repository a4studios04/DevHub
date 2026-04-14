// ui/OutputConsole.kt
package com.devhub.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devhub.output.LogLevel
import com.devhub.output.LogLine

@Composable
fun OutputConsole(logs: List<LogLine>, onClear: () -> Unit) {
    val listState = rememberLazyListState()

    LaunchedEffect(logs.size) {
        if (logs.isNotEmpty()) listState.animateScrollToItem(logs.size - 1)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Spacer(Modifier.weight(1f))
            TextButton(onClick = onClear) { Text("Clear") }
        }
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 12.dp)
        ) {
            items(logs, key = { "${it.timestamp}-${it.text.hashCode()}" }) { line ->
                LogLineView(line)
            }
        }
    }
}

@Composable
fun LogLineView(line: LogLine) {
    val color = when (line.level) {
        LogLevel.SUCCESS -> Color(0xFF4CAF50)
        LogLevel.ERROR   -> Color(0xFFEF5350)
        LogLevel.WARNING -> Color(0xFFFFB300)
        LogLevel.DEBUG   -> Color(0xFF90A4AE)
        LogLevel.INFO    -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 1.dp)
    ) {
        Text(
            text = line.timestamp,
            color = MaterialTheme.colorScheme.outline,
            fontSize = 11.sp,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.width(68.dp)
        )
        Text(
            text = line.text,
            color = color,
            fontSize = 12.sp,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.fillMaxWidth()
        )
    }
}