package com.example.tlms.model

data class Module(
    val title: String,
    val content: String
)

data class Course(
    val id: String,
    val title: String,
    val description: String,
    val durationHours: Int,
    val priceRub: Int,
    val progress: Float,
    val modules: List<Module>
)


