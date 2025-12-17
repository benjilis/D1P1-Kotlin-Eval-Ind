package com.example.kotlinarchiecture.ui.screen.ChampionScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlinarchiecture.domain.model.Champion

@Composable
fun ChampionScreen() {

    val viewModel= viewModel{ ChampionViewModel() }
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadChampion()
    }

    Column(

    ) {


        when {
            state.isLoading -> Text("Chargement...")
            state.error != null -> Text("Erreur : ${state.error}")

            state.champion != null -> {
                ChampionCard(champion = state.champion!!)
            }
            else -> Text("Prêt à charger un champion")
        }

        Button(
            onClick = {
                //sound
                viewModel.loadChampion()
            }
        ) {
            Text("Charger un champion")
        }
    }
}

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
            Text(text = "Attributs : ${champion.Attributes}")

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
            Attributes = "Assassin • Fighter"
        )
    )
}
