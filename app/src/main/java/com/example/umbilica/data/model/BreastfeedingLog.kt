package com.example.umbilica.data.model

enum class BreastSide {
    LEFT, RIGHT, BOTH
}

enum class MilkStorageLocation {
    FRIDGE, FREEZER, FEEDING_NOW, ROOM_TEMP
}

data class BreastfeedingLog(
    val id: String,
    val timestamp: String,
    val sessionDurationMinutes: Int,
    val breastSide: BreastSide,
    val pumpVolumeMl: Int = 0,
    val milkStorageLocation: MilkStorageLocation = MilkStorageLocation.FEEDING_NOW,
    val notes: String = ""
)
