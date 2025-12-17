package com.example.kotlinarchiecture.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Class qui gere les destinations pour la navigation
 */
sealed class Destinations {

    @Serializable
    object ChampionScreen: Destinations()

    @Serializable
    object ProposeScreen: Destinations()
}