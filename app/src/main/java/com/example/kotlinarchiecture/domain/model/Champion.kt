package com.example.kotlinarchiecture.domain.model

/**
 * Class manipuler par la couche UI
 */
data class Champion (
    val champName: String,
    val resource: String,
    val range: Int,
    val armor: Int,
    val releaseDate: String,
    val attributes: String,
)