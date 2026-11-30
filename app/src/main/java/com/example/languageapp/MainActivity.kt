package com.example.languageapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.languageapp.model.Category
import com.example.languageapp.UICOM.components.FlashcardCard
import com.example.languageapp.screens.FlashcardScreen
import com.example.languageapp.screens.HomeScreen
import com.example.languageapp.screens.ProgressScreen
import com.example.languageapp.screens.QuizScreen
import com.example.languageapp.ui.theme.LanguageAppTheme
import com.example.languageapp.viewModel.LearningViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState : Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LanguageAppTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    AppNavHost()
                }
            }
        }
    }
}

@Composable
fun AppNavHost(vm: LearningViewModel = viewModel()) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home")
    {
        composable("home") {
            HomeScreen(
                vm = vm,
                onCategory = { navController.navigate("flashcards/${it.name}") },
                onDaily = { navController.navigate("daily") },
                onQuiz = { navController.navigate("quiz/all") },
                onProgress = { navController.navigate("progress") }
            )
        }

        composable("daily") {
            FlashcardScreen(
                title = "Today's Lesson",
                words = vm.dailyLesson(),
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }

        composable("flashcards/{category}") { entry ->
            val category = Category.valueOf(entry.arguments?.getString("category") ?: Category.VOCABULARY.name)
            FlashcardScreen(
                title = category.title,
                words = vm.wordsFor(category),
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }

        composable("quiz/{category}") { entry ->
            val arg = entry.arguments?.getString("category")
            val category = if (arg == null || arg == "all") null else Category.valueOf(arg)
            QuizScreen(
                category = category,
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }

        composable("progress") {
            ProgressScreen(vm = vm, onBack = { navController.popBackStack() })
        }
    }
}

