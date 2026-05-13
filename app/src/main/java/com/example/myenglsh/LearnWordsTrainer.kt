package com.example.myenglsh

import android.R
import com.google.android.material.color.utilities.Variant



data class Word(
    val original: String,
    val translate: String,
    var learned: Boolean = false,
)

data class Question(
    val variants: List<Word>,
    val correctAnswer: Word,
)

class LearnWordsTrainer {
    private val dictionary = listOf(
        Word(original = "Vogon", translate = "Борон"),
        Word(original = "Babel fish", translate = "Бабец рыба"),
        Word(original = "Gargle Blaster", translate = "Громоглаз"),
        Word(original = "Hyperdrive", translate = "Гипердвигатель"),
        Word(original = "Hooloovoo", translate = "Хулибу"),
        Word(original = "Magrathea", translate = "Магрэта"),
        Word(original = "Infinite Improbability", translate = "Бесконечная Вероятность"),
        Word(original = "Hyper Space", translate = "Гиперпространство"),
        Word(original = "Guidebook", translate = "Путеводитель"),
        Word(original = "Starship", translate = "Звездолет"),
        Word(original = "Towel", translate = "Полотенце"),
        Word(original = "Paranoid Android", translate = "Параноидальный Андроид"),
        Word(original = "Pan Galactic", translate = "Паганкантический"),
        Word(original = "Deep Thought", translate = "Глубокая Мысль"),
        Word(original = "Teleport", translate = "Телепорт"),
        Word(original = "Mind", translate = "Разум"),
        Word(original = "Universe", translate = "Вселенная"),
        Word(original = "Hitchhiker", translate = "Автостопщик"),
    )

    private var currentQuestion: Question? = null

    fun getNextQuestion(): Question? {
        val notLearnedList = dictionary.filter { !it.learned }
        if (notLearnedList.isEmpty()) return null

        val questionWords = if (notLearnedList.size < NUMBER_OF_ANSWERS) {
            val learnedList = dictionary.filter { it.learned }.shuffled()
            notLearnedList.shuffled()
                .take(NUMBER_OF_ANSWERS) + learnedList
                .take(NUMBER_OF_ANSWERS - notLearnedList.size)
        } else {
            notLearnedList.shuffled().take(NUMBER_OF_ANSWERS)
        }.shuffled()

        val correctAnswer = questionWords.random()

        currentQuestion = Question(
            variants = questionWords,
            correctAnswer = correctAnswer,
        )

        return currentQuestion
    }

    fun checkAnswer(userAnswerIndex: Int?): Boolean {
        return currentQuestion?.let { question ->
            val correctAnswerId = question.variants.indexOf(question.correctAnswer)
            if (correctAnswerId == userAnswerIndex) {
                question.correctAnswer.learned = true
                true
            } else {
                false
            }
        } ?: false
    }

    companion object {
        const val NUMBER_OF_ANSWERS = 4
    }
}