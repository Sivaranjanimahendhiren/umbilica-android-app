package com.example.umbilica.data.model

enum class AppointmentType {
    IN_PERSON, VIDEO_CALL, CHAT_CONSULTATION
}

enum class AppointmentStatus {
    UPCOMING, COMPLETED, CANCELLED
}

data class Doctor(
    val id: String,
    val name: String,
    val title: String,
    val specialty: String,
    val hospital: String,
    val rating: Double,
    val reviewCount: Int,
    val experienceYears: Int,
    val consultationFeeDollars: Double,
    val bio: String,
    val availableSlots: List<String>,
    val avatarUrl: String = "",
    val isEmergencyAvailable: Boolean = true
)

data class Appointment(
    val id: String,
    val doctorId: String,
    val doctorName: String,
    val specialty: String,
    val appointmentDate: String,
    val appointmentTimeSlot: String,
    val type: AppointmentType,
    val status: AppointmentStatus,
    val meetingLink: String? = null,
    val notes: String = ""
)
