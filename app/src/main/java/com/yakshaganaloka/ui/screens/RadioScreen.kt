package com.yakshaganaloka.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yakshaganaloka.data.RadioClip

@Composable
fun RadioScreen() {
    val sampleClips = listOf(
        RadioClip("1", "Kaurava Pandava Dialogue", "Siddakatte Chennappa", "", "5:30"),
        RadioClip("2", "Bhasmasura Mohini", "Chittani Ramachandra", "", "10:15"),
        RadioClip("3", "Sudhanva Moksha", "Various Artists", "", "8:45")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Talamaddale Radio",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Text(text = "Famous dialogues and songs", style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(24.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(sampleClips) { clip ->
                RadioClipItem(clip)
            }
        }
    }
}

@Composable
fun RadioClipItem(clip: RadioClip) {
    var isPlaying by remember { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = clip.title, style = MaterialTheme.typography.titleMedium)
                Text(text = clip.artistName, style = MaterialTheme.typography.bodySmall)
                Text(text = "Duration: ${clip.duration}", style = MaterialTheme.typography.labelSmall)
            }
            IconButton(
                onClick = { isPlaying = !isPlaying },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                    contentDescription = if (isPlaying) "Stop" else "Play"
                )
            }
        }
    }
}
