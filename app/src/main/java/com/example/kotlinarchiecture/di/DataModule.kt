package com.example.kotlinarchiecture.di


import com.example.kotlinarchiecture.data.ktorClient
import com.example.kotlinarchiecture.data.repositoryImpl.ChampionRepositoryImpl
import com.example.kotlinarchiecture.domain.repository.ChampionRepository
import com.example.kotlinarchiecture.ui.components.SoundManager
import io.ktor.client.HttpClient
import org.koin.dsl.module

/**
 * Module de dépendances Koin .
 * * Utilise [get] pour la résolution automatique des dépendances entre ces composants.
 */
val dataModule = module {
    single<ChampionRepository> { ChampionRepositoryImpl(get()) }
    single<HttpClient> { ktorClient() }
    single { SoundManager(get()) }
}