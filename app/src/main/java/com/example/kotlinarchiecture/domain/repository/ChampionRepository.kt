package com.example.kotlinarchiecture.domain.repository

import com.example.kotlinarchiecture.domain.model.Champion
import com.example.kotlinarchiecture.domain.model.Quiz

interface ChampionRepository {
    suspend fun getMockChampion(): Champion

}