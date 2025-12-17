package com.example.kotlinarchiecture.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json

fun ktorClient(): HttpClient {
    return HttpClient {
        install(ContentNegotiation) { json() }
    }
}