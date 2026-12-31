package com.example.umbilica.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute : NavKey {
    @Serializable
    data object Dashboard : AppRoute

    @Serializable
    data object Community : AppRoute

    @Serializable
    data object Calendar : AppRoute

    @Serializable
    data object Discover : AppRoute

    @Serializable
    data object Tools : AppRoute

    @Serializable
    data object KickTracker : AppRoute

    @Serializable
    data object ContractionTimer : AppRoute

    @Serializable
    data object IsItSafe : AppRoute

    @Serializable
    data object SmartwatchVitals : AppRoute

    @Serializable
    data object BumpieJournal : AppRoute

    @Serializable
    data object SymptomLogger : AppRoute

    @Serializable
    data object DocumentVault : AppRoute

    @Serializable
    data object HospitalFinder : AppRoute

    @Serializable
    data object AiMedicalAnalyser : AppRoute

    @Serializable
    data object DoctorConnect : AppRoute

    @Serializable
    data object EmergencySos : AppRoute

    @Serializable
    data object MentalWellness : AppRoute
}
