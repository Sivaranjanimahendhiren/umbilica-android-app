package com.example.umbilica.data.model

data class SleepStageBreakdown(
    val deepSleepMinutes: Int = 120,
    val remSleepMinutes: Int = 90,
    val lightSleepMinutes: Int = 210,
    val awakeMinutes: Int = 30
)

data class SmartwatchVitals(
    val heartRateBpm: Int = 74,
    val restingHeartRateBpm: Int = 68,
    val hrvMs: Int = 55,
    val bloodPressureSystolic: Int = 118,
    val bloodPressureDiastolic: Int = 78,
    val bloodOxygenSpo2: Int = 98,
    val bodyTempCelsius: Double = 36.8,
    val fetalHeartRateBpm: Int = 142,
    val respiratoryRateBrpm: Int = 16,
    val stressLevel: Int = 24, // 0-100 scale
    val stepCount: Int = 5420,
    val sleepHours: Double = 7.5,
    val sleepStages: SleepStageBreakdown = SleepStageBreakdown(),
    val lastUpdatedTime: String = "Just now",
    val deviceConnected: Boolean = true,
    val deviceBatteryPercent: Int = 88,
    val isAlertActive: Boolean = false,
    val alertMessage: String? = null
)

data class VitalHistoryPoint(
    val timestamp: String,
    val motherHeartRate: Int,
    val fetalHeartRate: Int,
    val bloodPressureSystolic: Int,
    val bloodPressureDiastolic: Int,
    val spo2: Int,
    val hrvMs: Int = 55,
    val respiratoryRate: Int = 16
)
