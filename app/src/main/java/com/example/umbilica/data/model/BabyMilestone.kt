package com.example.umbilica.data.model

enum class MilestoneCategory {
    MOTOR, COGNITIVE, SOCIAL, LANGUAGE, FEEDING_SLEEP
}

data class BabyMilestone(
    val id: String,
    val title: String,
    val description: String,
    val category: MilestoneCategory,
    val expectedMonthRange: String,
    val isAchieved: Boolean = false,
    val achievementDate: String? = null,
    val parentingTip: String
)
