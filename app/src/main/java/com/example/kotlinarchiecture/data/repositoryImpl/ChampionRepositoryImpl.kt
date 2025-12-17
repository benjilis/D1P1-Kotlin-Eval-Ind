package com.example.kotlinarchiecture.data.repositoryImpl

import ChampionDTO
import com.example.kotlinarchiecture.domain.model.Champion
import com.example.kotlinarchiecture.domain.repository.ChampionRepository
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*


/**
 * Repository permettant de gérer des champions.
 */
class ChampionRepositoryImpl(private val client: HttpClient): ChampionRepository {

    /**
     * Récupère une liste de champions factices basés sur les données de test.
     * @return Une liste de [ChampionDTO].
     * BIND
     */
    override suspend fun getMockChampion(): Champion {
        val dtoChampion = fetchChampionFromApi()
        return dtoChampion?.toDomain()
            ?: Champion(
            champName = "Akali",
            resource = "Energy",
            range =125,
            armor = 23,
            releaseDate = "2010-05-11",
            Attributes = "Assassin"

        )
    }

    //pour mapper
    fun ChampionDTO.toDomain(): Champion {
        return Champion(
            champName = champName,
            resource = resource,
            range = range,
            armor = armor,
            releaseDate = releaseDate,
            Attributes = Attributes
        )
    }

    private suspend fun fetchChampionFromApi(): ChampionDTO? {
        val url = "https://league-of-legends-galore.p.rapidapi.com/api/randomChamp"

        return try {
            val response: io.ktor.client.statement.HttpResponse = client.get(url) {
                // Ajout des headers spécifiques à ton API
                header("x-rapidapi-key", "865487982bmsh3656ed1dad8dd6cp1d2be7jsnd0be9e304c50")
                header("x-rapidapi-host", "league-of-legends-galore.p.rapidapi.com")
            }

            if (response.status == HttpStatusCode.OK) {
                // On décode la liste
                val list = response.body<List<ChampionDTO>>()

                // On prend le premier (puisqu'il n'y en a qu'un dans ton exemple)
                list.firstOrNull()
            } else {
                null
            }

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}