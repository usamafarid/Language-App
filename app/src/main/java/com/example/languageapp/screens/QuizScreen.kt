package com.example.languageapp.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.languageapp.model.Category
import com.example.languageapp.viewModel.LearningViewModel

@Composable
fun QuizScreen(
    category: Category?,
    vm: LearningViewModel,
    onBack: () -> Unit
) {
    val language by vm.language.collectAsState()
    val questions = remember(category, language) { vm.buildQuiz(category) }

    var current by remember(questions) { mutableIntStateOf(0) }
    var score by remember(questions) { mutableIntStateOf(0) }
    var selected by remember(questions) { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = "Quiz — ${category?.title ?: "All Categories"}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        if (questions.isEmpty()) {
            Text("No quiz questions available.")
            return@Column
        }

        if (current >= questions.size) {
            // Result screen
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Quiz Complete!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Text("Score: $score / ${questions.size}", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(24.dp))
                Button(onClick = {
                    vm.recordQuiz(score, questions.size)
                    onBack()
                }) { Text("Save & Finish") }
            }
            return@Column
        }

        val q = questions[current]

        Text("Question ${current + 1} of ${questions.size}", color = Color.Gray)
        Text("Translate to ${language.displayName}:", style = MaterialTheme.typography.titleMedium)
        Text(
            text = q.word.translation,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        q.options.forEachIndexed { idx, option ->
            val containerColor = when {
                selected == null -> MaterialTheme.colorScheme.primary
                idx == q.correctIndex -> Color(0xFF2E7D32)
                idx == selected -> Color(0xFFC62828)
                else -> Color.LightGray
            }
            Button(
                onClick = {
                    if (selected == null) {
                        selected = idx
                        if (idx == q.correctIndex) score++
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = containerColor),
                modifier = Modifier.fillMaxWidth()
            ) { Text(option) }
        }

        if (selected != null) {
            Text(
                "${q.word.original} = ${q.word.translation}",
                color = Color.Gray
            )
            Button(
                onClick = {
                    selected = null
                    current++
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (current == questions.lastIndex) "See Result" else "Next")
            }
        }
    }
}