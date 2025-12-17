package com.example.kotlinarchiecture.ui.screen.ChampionScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.kotlinarchiecture.domain.model.Champion
import com.example.kotlinarchiecture.ui.components.Footer
import com.example.kotlinarchiecture.ui.components.vibrerTelephone

/**
 * Ecran principal pour afficher les détails d'un champion
 * Gère l'affichage
 */
@Composable
fun ChampionScreen(navController: NavHostController) {

    // Récupère le ViewModel
    val viewModel= viewModel{ ChampionViewModel() }
    val state by viewModel.state.collectAsState()

    //Pas super a revoir
    //val soundManager: SoundManager = koinInject()
    val context = LocalContext.current

    // ========================================================================
    // UTILISATION JUDICIEUSE DU CYCLE DE VIE (pour compétence)
    // 1. LaunchedEffect(Unit) : Garantit que le chargement initial ne se lance
    //    qu'une seule fois à l'entrée du composant
    // 2. collectAsState() : Lie le cycle de vie de l'UI à celui des données du
    //    ViewModel pour assuréer la mise à jour automatique
    // 3. ViewModel : Utilisé ici pour maintenir l'état des données même lors
    //    d'une rotation d'écran
    // ========================================================================



    // Charge le champion automatiquement au lancement de l'écran
    LaunchedEffect(Unit) {
        viewModel.loadChampion()
    }


    Scaffold(
        bottomBar = { Footer(navController) } // Menu en bas de l'écran
    ) {
        innerPadding->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color.White)
        ) {

            //version classeique
//            if (state.isLoading) {
//                Text("Chargement...")
//            }
//            else if (state.error != null) {
//                Text("Erreur : ${state.error}")
//            }
//
//            else if (state.champion != null) {
//                ChampionCard(champion = state.champion!!)
//            }
//
//            else {
//                Text("Prêt à charger un champion")
//            }

            when {
                state.isLoading -> Text("Chargement...")
                state.error != null -> Text("Erreur : ${state.error}")

                state.champion != null -> {
                    ChampionCard(champion = state.champion!!)
                }
                else -> Text("Prêt à charger un champion")
            }

            // Bouton pour rafraîchir le champion
            Button(
                onClick = {
                    //soundManager.playSound(R.raw.soundboutonrefresh)
                    viewModel.loadChampion()
                    vibrerTelephone(context, 50)
                }
            ) {
                Text("Charger un champion")
            }
        }
    }


}

/**
 * Composant qui affiche les infos du champion dans une carte.
 * @param champion Les données du champion à afficher.
 */
@Composable
fun ChampionCard(
    champion: Champion
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = champion.champName,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Ressource : ${champion.resource}")
            Text(text = "Portée : ${champion.range}")
            Text(text = "Armure : ${champion.armor}")
            Text(text = "Attributs : ${champion.attributes}")

            Spacer(modifier = Modifier.height(8.dp))


            Text(
                text = "Sorti le : ${champion.releaseDate}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChampionCardPreview() {
    ChampionCard(
        champion = Champion(
            champName = "Fizz",
            resource = "Mana",
            range = 175,
            armor = 22,
            releaseDate = "2011-11-15",
            attributes = "Assassin • Fighter"
        )
    )
}
