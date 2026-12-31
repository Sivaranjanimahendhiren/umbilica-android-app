package com.example.umbilica.data.model

data class BabyProfile(
    val id: String = "baby_1",
    val name: String = "Baby Maya",
    val birthDate: String = "2026-06-12",
    val isBorn: Boolean = false, // false = Fetus tracking mode, true = Newborn tracking mode
    val currentGestationalWeek: Int = 28,
    val estimatedWeightGrams: Int = 1150,
    val estimatedLengthCm: Double = 37.6,
    val fruitComparison: String = "Large Eggplant 🍆",
    val gender: String = "Female",
    val bloodType: String = "O+",
    val allergies: List<String> = listOf("None reported"),
    val pediatricianName: String = "Dr. Robert Chen, MD",
    val photoUrl: String = ""
)
