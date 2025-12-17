package com.example.kotlinarchiecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlinarchiecture.ui.screen.ChampionScreen.ChampionScreen
import com.example.kotlinarchiecture.ui.screen.QuizScreen
import com.example.kotlinarchiecture.ui.screen.QuizViewModel
import com.example.kotlinarchiecture.ui.theme.KotlinArchiectureTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppContent()
        }
    }
}

@Composable
fun AppContent() {
    // Récupération du ViewModel via Koin
    val viewModel: QuizViewModel = koinViewModel()

    MaterialTheme {

        ChampionScreen()

    }
}