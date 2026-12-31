package com.example.umbilica.data.model

enum class RoutineCategory {
    MEDITATION, BREATHING, POSTNATAL_YOGA, PRENATAL_STRETCH, AFFIRMATION, SLEEP_HYGIENE
}

data class MoodLog(
    val id: String,
    val date: String,
    val moodScore: Int, // 1 to 5
    val moodLabel: String,
    val selectedFeelings: List<String>,
    val journalNotes: String
)

data class WellnessRoutine(
    val id: String,
    val title: String,
    val category: RoutineCategory,
    val durationMinutes: Int,
    val description: String,
    val iconIdentifier: String,
    val isCompletedToday: Boolean = false
)
