package com.example.umbilica.data.model

enum class CareGapCategory {
    VACCINATION, ULTRASOUND, BLOOD_TEST, DENTAL_CHECKUP, MENTAL_WELLNESS, POSTPARTUM_CHECK
}

enum class CareGapUrgency {
    LOW, MEDIUM, HIGH, CRITICAL
}

data class CareGap(
    val id: String,
    val title: String,
    val category: CareGapCategory,
    val urgencyLevel: CareGapUrgency,
    val actionItem: String,
    val isResolved: Boolean = false,
    val dueDate: String,
    val resolutionDate: String? = null,
    val clinicalReasoning: String = ""
)
