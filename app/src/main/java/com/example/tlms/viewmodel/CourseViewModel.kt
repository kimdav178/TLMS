package com.example.tlms.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.lifecycle.ViewModel
import com.example.tlms.model.Course
import com.example.tlms.model.Module
import kotlin.random.Random

class CourseViewModel : ViewModel() {
    private val sampleModules = listOf(
        Module("Введение", "Что такое тестирование и зачем оно нужно."),
        Module("История тестирования", "Краткий экскурс в эволюцию QA."),
        Module("Установка и настройка", "Готовим окружение для практики.")
    )

    private val _courses = mutableStateListOf(
        Course(
            id = "qa_basics",
            title = "Тестирование ПО: базовый курс",
            description = "Основы QA: виды, уровни, техники и инструменты.",
            durationHours = 12,
            priceRub = 1500,
            progress = 0.0f,
            modules = sampleModules
        ),
        Course(
            id = "mobile_testing",
            title = "Мобильное тестирование",
            description = "Практики тестирования iOS/Android приложений.",
            durationHours = 10,
            priceRub = 1900,
            progress = 0.0f,
            modules = sampleModules
        )
    )

    val courses: List<Course> get() = _courses

    val startedCourses = mutableStateMapOf<String, Boolean>()

    val availableCards = listOf("VISA ***1234", "MC ***5678")

    fun getCourseById(id: String): Course? = _courses.find { it.id == id }

    fun markStarted(id: String) { startedCourses[id] = true }

    fun updateProgress(id: String, progress: Float) {
        val idx = _courses.indexOfFirst { it.id == id }
        if (idx >= 0) {
            val c = _courses[idx]
            _courses[idx] = c.copy(progress = progress.coerceIn(0f, 1f))
        }
    }
}
