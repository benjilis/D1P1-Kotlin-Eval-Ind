package com.example.kotlinarchiecture.ui.screen.ChampionScreen

import com.example.kotlinarchiecture.domain.model.Champion
import java.util.Optional.empty

data class ChampionState (
    val isLoading:Boolean=false,
    val champion: Champion? = null,
    val error: String?=null
)