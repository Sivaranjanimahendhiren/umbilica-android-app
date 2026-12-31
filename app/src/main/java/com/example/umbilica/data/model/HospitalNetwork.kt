package com.example.umbilica.data.model

enum class BedAvailabilityStatus {
    AVAILABLE, LIMITED, CRITICAL_FULL
}

enum class BloodBankStatus {
    STOCKED, ADEQUATE, CRITICAL_A_NEG, CRITICAL_O_NEG
}

data class HospitalNetworkItem(
    val id: String,
    val hospitalName: String,
    val address: String,
    val distanceKm: Double,
    val maternityBedAvailability: BedAvailabilityStatus,
    val availableMaternityBeds: Int,
    val icuBedsAvailable: Int,
    val bloodBankStatus: BloodBankStatus,
    val ambulanceContact: String,
    val emergencyPhone: String,
    val rating: Double = 4.8,
    val isPartnerHospital: Boolean = true
)
