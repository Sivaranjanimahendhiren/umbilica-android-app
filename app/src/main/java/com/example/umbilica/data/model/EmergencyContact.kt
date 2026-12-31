package com.example.umbilica.data.model

enum class SosDispatchStage {
    IDLE, COUNTDOWN, NOTIFYING_CONTACTS, AMBULANCE_EN_ROUTE, RESOLVED
}

data class EmergencyContact(
    val id: String,
    val name: String,
    val relationship: String,
    val phoneNumber: String,
    val isPrimary: Boolean = false,
    val notifyOnSos: Boolean = true
)

data class SosState(
    val isSosActive: Boolean = false,
    val triggerTime: String? = null,
    val latitude: Double = 37.7749,
    val longitude: Double = -122.4194,
    val currentAddress: String = "742 Evergreen Terrace, San Francisco, CA",
    val statusText: String = "Monitoring normal",
    val dispatchStage: SosDispatchStage = SosDispatchStage.IDLE
)
