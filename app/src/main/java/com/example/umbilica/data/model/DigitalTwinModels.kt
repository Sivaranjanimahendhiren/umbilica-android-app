package com.example.umbilica.data.model

enum class VaccineStatus {
    SCHEDULED, COMPLETED, OVERDUE, OPTIONAL
}

data class VaccineScheduleItem(
    val id: String,
    val vaccineName: String,
    val targetAgeOrWeek: String,
    val dueDate: String,
    val dosage: String,
    val status: VaccineStatus,
    val notes: String = ""
)

data class GrowthStats(
    val fetalWeightGrams: Int,
    val fetalLengthCm: Double,
    val headCircumferenceMm: Double,
    val abdominalCircumferenceMm: Double,
    val femurLengthMm: Double,
    val growthPercentile: Int
)

data class MotherBabyDigitalTwin(
    val maternalId: String = "mother_1",
    val babyId: String = "baby_1",
    val gestationalWeek: Int = 28,
    val daysToGo: Int = 84,
    val babySizeComparison: String = "Large Eggplant 🍆",
    val babySizeDescription: String = "Baby is about 37.6 cm long and weighs around 1,150 grams.",
    val growthStats: GrowthStats = GrowthStats(
        fetalWeightGrams = 1150,
        fetalLengthCm = 37.6,
        headCircumferenceMm = 262.0,
        abdominalCircumferenceMm = 238.1,
        femurLengthMm = 52.4,
        growthPercentile = 54
    ),
    val vaccineSchedule: List<VaccineScheduleItem> = listOf(
        VaccineScheduleItem(
            id = "vax_1",
            vaccineName = "Tdap (Tetanus, Diphtheria, Pertussis)",
            targetAgeOrWeek = "Week 27-36",
            dueDate = "2026-04-05",
            dosage = "Single Dose 0.5 mL",
            status = VaccineStatus.SCHEDULED,
            notes = "Recommended in third trimester to transfer antibodies to baby."
        ),
        VaccineScheduleItem(
            id = "vax_2",
            vaccineName = "Influenza (Flu Shot)",
            targetAgeOrWeek = "Any Trimester",
            dueDate = "2025-11-15",
            dosage = "Single Dose 0.5 mL",
            status = VaccineStatus.COMPLETED,
            notes = "Administered at primary health center."
        ),
        VaccineScheduleItem(
            id = "vax_3",
            vaccineName = "Hepatitis B (Newborn Dose 1)",
            targetAgeOrWeek = "At Birth (0-24 hrs)",
            dueDate = "2026-06-15",
            dosage = "0.5 mL IM",
            status = VaccineStatus.SCHEDULED,
            notes = "Hospital delivery protocol."
        )
    )
)
