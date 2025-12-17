package com.example.kotlinarchiecture.ui.screen

import androidx.lifecycle.ViewModel
import com.example.kotlinarchiecture.domain.model.Quiz
import com.example.kotlinarchiecture.domain.repository.QuizRepository

class QuizViewModel(private val repository: QuizRepository) : ViewModel() {

    val quizzes: List<Quiz> = repository.getQuizzes()

}