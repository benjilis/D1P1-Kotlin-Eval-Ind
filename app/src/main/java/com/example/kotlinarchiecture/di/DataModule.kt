package com.example.kotlinarchiecture.di;



import com.example.kotlinarchiecture.data.ktorClient
import com.example.kotlinarchiecture.data.repositoryImpl.ChampionRepositoryImpl
import com.example.kotlinarchiecture.data.repositoryImpl.QuizRepositoryImpl
import com.example.kotlinarchiecture.domain.repository.ChampionRepository
import com.example.kotlinarchiecture.domain.repository.QuizRepository
import com.example.kotlinarchiecture.ui.screen.QuizViewModel
import io.ktor.client.HttpClient
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val dataModule = module {
    single<QuizRepository> { QuizRepositoryImpl() }
    single<ChampionRepository> { ChampionRepositoryImpl(get()) }
    viewModel { QuizViewModel(get()) }
    single<HttpClient> { ktorClient() }
}