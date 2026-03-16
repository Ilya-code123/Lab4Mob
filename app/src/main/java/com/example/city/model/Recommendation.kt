package com.example.city.model

data class Recommendation(
    val id: Int,
    val title: String,
    val description: String,
    val iconRes: Int,
    val category: String,
    val address: String,
    val workingHours: String,
    val rating: Float
)