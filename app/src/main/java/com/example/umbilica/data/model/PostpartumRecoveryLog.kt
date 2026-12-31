package com.example.umbilica.data.model

enum class DeliveryType {
    VAGINAL, C_SECTION, ASSISTED_VAGINAL
}

data class PostpartumRecoveryLog(
    val id: String,
    val date: String,
    val daysPostpartum: Int,
    val deliveryType: DeliveryType,
    val painScore: Int, // 0 to 10
    val pelvicFloorProgress: Int, // 1 to 5 scale
    val mentalScore: Int, // 1 to 5 scale
    val lochiaStatus: String = "Normal healing",
    val surgicalSiteCondition: String = "Clean & dry",
    val notes: String = ""
)
