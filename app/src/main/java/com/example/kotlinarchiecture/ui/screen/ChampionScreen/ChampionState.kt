package com.example.kotlinarchiecture.ui.screen.ChampionScreen

import com.example.kotlinarchiecture.domain.model.Champion
/**
 * Représente l'état de l'écran Champion.
 */
data class ChampionState (
    val isLoading:Boolean=false,
    // Contient les données du champion une fois récupérées (null au début vu qu'il faut attendre que ca charge (async))
    val champion: Champion? = null,
    val error: String?=null
)