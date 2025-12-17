package com.example.kotlinarchiecture.di;



import com.example.kotlinarchiecture.data.repositoryImpl.QuizRepositoryImpl
import com.example.kotlinarchiecture.domain.repository.QuizRepository
import com.example.kotlinarchiecture.ui.screen.QuizViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val dataModule = module {
    single<QuizRepository> { QuizRepositoryImpl() }
    viewModel { QuizViewModel(get()) }

}