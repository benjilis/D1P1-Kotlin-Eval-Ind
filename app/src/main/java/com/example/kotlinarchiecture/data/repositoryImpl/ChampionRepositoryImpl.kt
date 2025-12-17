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
     * @return Une liste de [Champion] Bind via toDomaine
     * si la call d'api a échouer alors on renvoie une liste Mocker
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
            attributes = "Assassin"

        )
    }


    /**
     * Bind un [ChampionDTO] vers un [Champion]
     */
    fun ChampionDTO.toDomain(): Champion {
        return Champion(
            champName = champName,
            resource = resource,
            range = range,
            armor = armor,
            releaseDate = releaseDate,
            attributes = attributes
        )
    }


    /**
     * Récupère un  [ChampionDTO] de l'api league-of-legends-galore
     * @return Une liste de [ChampionDTO].
     * Gere le call HTTP GET et Bind vers  [ChampionDTO]
     */
    private suspend fun fetchChampionFromApi(): ChampionDTO? {
        val url = "https://league-of-legends-galore.p.rapidapi.com/api/randomChamp"

        return try {
            val response: io.ktor.client.statement.HttpResponse = client.get(url) {
                header("x-rapidapi-key", "865487982bmsh3656ed1dad8dd6cp1d2be7jsnd0be9e304c50")
                header("x-rapidapi-host", "league-of-legends-galore.p.rapidapi.com")
            }
            //si OK alors call http réussi
            if (response.status == HttpStatusCode.OK) {
                val list = response.body<List<ChampionDTO>>()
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