package com.example.kotlinarchiecture


import android.app.Application
import com.example.kotlinarchiecture.di.dataModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class QuizArchiApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Initialisation de Koin
        startKoin {
            // Fournir le contexte Android
            androidContext(this@QuizArchiApplication)
            // Charger les modules de dépendances
            modules(dataModule)
        }
    }
}