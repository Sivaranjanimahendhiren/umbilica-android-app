package com.example.umbilica.data.model

enum class DocumentCategory {
    LAB_RESULT, ULTRASOUND_SCAN, PRESCRIPTION, INSURANCE, DISCHARGE_SUMMARY, VACCINATION_CARD
}

data class DocumentVaultItem(
    val id: String,
    val title: String,
    val category: DocumentCategory,
    val uploadDate: String,
    val originalFormat: String, // PDF, JPG, PNG
    val aiSummaryPdfLink: String = "",
    val fileSizeMb: Double = 1.2,
    val isConfidential: Boolean = true,
    val notes: String = ""
)
