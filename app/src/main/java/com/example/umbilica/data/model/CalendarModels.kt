package com.example.umbilica.data.model

import kotlinx.serialization.Serializable

enum class CalendarEventType {
    MILESTONE,
    BUMPIE,
    NOTE,
    SYMPTOM,
    APPOINTMENT
}

@Serializable
data class CalendarEvent(
    val id: String,
    val date: String, // Format: "YYYY-MM-DD", e.g. "2025-02-20"
    val weekNumber: Int = 12,
    val title: String,
    val description: String,
    val type: CalendarEventType,
    val categoryBadge: String = "12 weeks",
    val timestamp: String = "All day"
)
