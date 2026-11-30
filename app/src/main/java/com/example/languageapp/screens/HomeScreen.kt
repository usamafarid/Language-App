package com.example.languageapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.languageapp.model.Category
import com.example.languageapp.model.Language
import com.example.languageapp.viewModel.LearningViewModel
@Composable
fun HomeScreen(
    vm: LearningViewModel,
    onCategory: (Category) -> Unit,
    onDaily: () -> Unit,
    onQuiz: () -> Unit,
    onProgress: () -> Unit
) {
    val language by vm.language.collectAsState()
    val dailyWords = remember(language) { vm.dailyLesson() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Learn a Language", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Choose a language to start", color = Color.Gray)
        }

        item {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Language.entries.forEach { lang ->
                    FilterChip(
                        selected = lang == language,
                        onClick = { vm.selectLanguage(lang) },
                        label = { Text("${lang.flag} ${lang.displayName}") }
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("Today's Lesson", color = Color.White, fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge)
                    Text("${dailyWords.size} new words waiting for you", color = Color.White)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = onDaily) { Text("Start Lesson") }
                }
            }
        }

        item {
            Text("Categories", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        }

        items(Category.entries) { category ->
            val count = vm.wordsFor(category).size
            Card(
                onClick = { onCategory(category) },
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(category.emoji, style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(0.dp))
                    Column(Modifier.padding(start = 16.dp)) {
                        Text(category.title, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleMedium)
                        Text("$count words", color = Color.Gray)
                    }
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                Button(onClick = onQuiz, modifier = Modifier.weight(1f)) { Text("Take Quiz") }
                OutlinedButton(onClick = onProgress, modifier = Modifier.weight(1f)) { Text("My Progress") }
            }
        }
    }
}