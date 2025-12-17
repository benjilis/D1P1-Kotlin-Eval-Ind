package com.example.kotlinarchiecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlinarchiecture.ui.navigation.Destinations
import com.example.kotlinarchiecture.ui.screen.AProposeScreen.ProposeScreen
import com.example.kotlinarchiecture.ui.screen.ChampionScreen.ChampionScreen
import com.example.kotlinarchiecture.ui.theme.KotlinArchiectureTheme

/**
 * Point d'entrée principal de l'application.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Permet d'afficher le contenu sous les barres du haut qui gene
        enableEdgeToEdge()

        setContent {
            // Applique le thème global du projet et force le dark mode pour le test
            KotlinArchiectureTheme(darkTheme = true) {
                // On appelle le contenu principal qui gère la navigation
                AppContent()
            }
        }
    }
}

/**
 * Gestionnaire de navigation principal.
 * C'est ici qu'on définit les routes et les écrans correspondants.
 */
@Composable
fun AppContent() {
    // Initialise la navigation
    val navController = rememberNavController()

    // Le NavHost définit le 'catalogue' des écrans disponibles, 'quel écrans est navigable'
    NavHost(
        navController = navController,
        startDestination = Destinations.ChampionScreen // Écran de départ
    ) {
        composable<Destinations.ChampionScreen> {
            ChampionScreen(navController)
        }


        composable<Destinations.ProposeScreen> {
            ProposeScreen(navController)
        }
    }
}
