package com.example.umbilica.data.model

enum class RiskLevel {
    LOW, MODERATE, HIGH
}

data class MaternalProfile(
    val id: String = "mother_1",
    val fullName: String = "Sophia Ray",
    val age: Int = 29,
    val gestationalAgeWeeks: Int = 28,
    val gestationalAgeDays: Int = 4,
    val dueDate: String = "2026-06-15",
    val bloodType: String = "O+",
    val riskStatus: RiskLevel = RiskLevel.LOW,
    val primaryObstetrician: String = "Dr. Elena Vance, MD",
    val hospitalName: String = "St. Jude Women's Hospital",
    val weightKg: Double = 65.5,
    val startingWeightKg: Double = 58.0,
    val heightCm: Double = 166.0,
    val medicalNotes: String = "First-time mother. Mild gestational iron deficiency, managed with supplements.",
    val emergencyContactName: String = "Marcus Ray (Husband)",
    val emergencyContactPhone: String = "+1 (555) 234-5678",
    val profilePhotoUrl: String = ""
)
