package com.example.umbilica.data.model

import kotlinx.serialization.Serializable

@Serializable
data class DashboardStory(
    val id: String,
    val categoryBadge: String,
    val title: String,
    val readTimeMinutes: Int = 3,
    val imageUrl: String = "",
    val summary: String,
    val fullContent: String
)
