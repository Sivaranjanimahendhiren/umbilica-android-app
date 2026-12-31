package com.example.umbilica.data.model

enum class SafetyStatus {
    SAFE, CAUTION, UNSAFE, CONSULT_DOCTOR
}

enum class SafetyCategory {
    FOOD, MEDICINE, EXERCISE, BEAUTY, ACTIVITY
}

enum class SymptomCategory {
    DIGESTIVE, MUSCULOSKELETAL, MOOD, NEUROLOGICAL, SKIN, GENERAL
}

data class KickLog(
    val id: String,
    val timestamp: String,
    val kickCount: Int,
    val durationSeconds: Int,
    val notes: String = ""
)

data class ContractionLog(
    val id: String,
    val startTime: String,
    val endTime: String,
    val durationSeconds: Int,
    val intervalSeconds: Int,
    val intensity: String = "Moderate", // Mild, Moderate, Strong
    val notes: String = ""
)

data class BumpieEntry(
    val id: String,
    val date: String,
    val gestationalWeek: Int,
    val photoUrl: String = "",
    val note: String = "",
    val weightKg: Double = 0.0
)

data class IsItSafeEntry(
    val id: String,
    val itemTitle: String,
    val safetyStatus: SafetyStatus,
    val category: SafetyCategory,
    val guidance: String,
    val evidenceSummary: String,
    val isFavorite: Boolean = false
)

data class SymptomLog(
    val id: String,
    val timestamp: String,
    val symptomName: String,
    val severity: Int, // 1-5
    val category: SymptomCategory,
    val notes: String = ""
)

data class BirthPreferences(
    val id: String = "bp_1",
    val deliveryPreference: String = "Vaginal Delivery",
    val painManagement: String = "Epidural on Request",
    val laborSupportPersons: List<String> = listOf("Husband (Marcus)", "Doula (Sarah)"),
    val atmosphere: String = "Dim lighting, soothing acoustic music, minimal room interruptions",
    val immediateNewbornCare: String = "Immediate skin-to-skin contact, delayed cord clamping (2 mins), immediate breastfeeding",
    val medicalInterventionsNote: String = "Please consult before administering episiotomy or Pitocin."
)
