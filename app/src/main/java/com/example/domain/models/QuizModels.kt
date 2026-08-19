package com.example.domain.models

data class QuizQuestion(
    val id: String,
    val projectNumber: Int,
    val topic: String,
    val questionText: String,
    val questionArabic: String? = null,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String,
    val explanationArabic: String? = null,
    val eddirasaSourceRef: String = "Eddirasa 3AS - Barème Officiel",
    val difficulty: String = "Moyen" // Facile, Moyen, Difficile (BAC)
)

data class Quiz(
    val id: String,
    val title: String,
    val arabicTitle: String,
    val description: String,
    val projectNumber: Int,
    val estimatedMinutes: Int,
    val questions: List<QuizQuestion>
)

data class QuizSessionState(
    val quiz: Quiz,
    val currentQuestionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerSubmitted: Boolean = false,
    val userAnswers: Map<Int, Int> = emptyMap(), // questionIndex -> selectedOption
    val isCompleted: Boolean = false,
    val score: Int = 0,
    val weakPoints: List<String> = emptyList(),
    val strongPoints: List<String> = emptyList()
)
