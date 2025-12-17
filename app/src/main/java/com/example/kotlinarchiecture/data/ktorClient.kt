package com.example.kotlinarchiecture.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json

/**
 * @return Une liste de [ktorClient].
 * Permet d'avoir un seul client tout a long du cycle de l'application
 * Utliser par l'injection de dépendance
 */
fun ktorClient(): HttpClient {
    return HttpClient {
        install(ContentNegotiation) { json() }
    }
}