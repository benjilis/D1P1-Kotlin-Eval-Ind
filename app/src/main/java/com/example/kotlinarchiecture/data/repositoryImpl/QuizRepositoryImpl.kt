package com.example.kotlinarchiecture.data.repositoryImpl

import com.example.kotlinarchiecture.data.model.QuizDataModel
import com.example.kotlinarchiecture.domain.model.Quiz
import com.example.kotlinarchiecture.domain.repository.QuizRepository


class QuizRepositoryImpl : QuizRepository {
    override fun getQuizzes(): List<Quiz> {
        // Liste statique pour simplifier
        val data = listOf(
            QuizDataModel(1, "Quelle est la capitale de la France ?", "Paris"),
            QuizDataModel(2, "Combien de continents ?", "7"),
            QuizDataModel(3, "test1", "test2")
        )
        // Mapping Data -> Domain
        return data.map { Quiz(it.id, it.question, it.answer) }
    }
}