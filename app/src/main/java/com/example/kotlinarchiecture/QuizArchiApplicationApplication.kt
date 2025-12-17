package com.example.kotlinarchiecture

import android.app.Application
import com.example.kotlinarchiecture.di.dataModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class QuizArchiApplicationApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@QuizArchiApplicationApplication)
            modules(listOf(dataModule))
        }
    }
}