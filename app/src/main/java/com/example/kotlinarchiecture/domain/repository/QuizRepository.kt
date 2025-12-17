package com.example.kotlinarchiecture.domain.repository;

import com.example.kotlinarchiecture.domain.model.Quiz

interface QuizRepository {
    fun getQuizzes(): List<Quiz>
}