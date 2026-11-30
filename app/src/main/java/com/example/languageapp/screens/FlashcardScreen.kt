package com.example.languageapp.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.languageapp.model.Word
import com.example.languageapp.UICOM.components.FlashcardCard
import com.example.languageapp.viewModel.LearningViewModel

@Composable
fun FlashcardScreen(
    title: String,
    words: List<Word>,
    vm: LearningViewModel,
    onBack: () -> Unit
) {
    var index by remember(title) { mutableIntStateOf(0) }
    val progress by vm.progress.collectAsState()

    if (words.isEmpty()) {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("No words available for this selection.")
            Button(onClick = onBack) { Text("Back") }
        }
        return
    }

    val word = words[index]
    val isLearned = word.id in progress.learnedIds
    val isLast = index == words.lastIndex

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text(title, style = androidx.compose.material3.MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        LinearProgressIndicator(
            progress = { (index + 1f) / words.size },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Card ${index + 1} of ${words.size}", color = Color.Gray)

        FlashcardCard(word = word, onSpeak = { vm.speak(word) })

        Button(
            onClick = { vm.markLearned(word) },
            enabled = !isLearned,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isLearned) "Learned ✓" else "Mark as learned")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { if (index > 0) index-- },
                enabled = index > 0,
                modifier = Modifier.weight(1f)
            ) { Text("Previous") }

            Button(
                onClick = {
                    if (isLast) onBack() else index++
                },
                modifier = Modifier.weight(1f)
            ) { Text(if (isLast) "Finish" else "Next") }
        }
    }
}