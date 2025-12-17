package com.example.kotlinarchiecture.domain.repository

import com.example.kotlinarchiecture.domain.model.Champion

/**
 * Contrat qui gere les Champion
 */
interface ChampionRepository {
    suspend fun getMockChampion(): Champion

}