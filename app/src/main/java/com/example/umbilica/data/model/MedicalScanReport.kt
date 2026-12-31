package com.example.umbilica.data.model

enum class ScanCategory {
    ULTRASOUND, BLOOD_WORK, GENETIC_NIPT, GLUCOSE_TEST, URINALYSIS, ECG
}

data class PdfMetadata(
    val fileName: String,
    val fileSizeMb: Double,
    val downloadUrl: String,
    val generatedDate: String
)

data class MedicalScanReport(
    val id: String,
    val title: String,
    val category: ScanCategory,
    val date: String,
    val doctorName: String,
    val facilityName: String,
    val summary: String,
    val aiFindings: List<String>,
    val ocrFindings: List<String> = emptyList(),
    val scanImageSummary: String = "High resolution fetal ultrasound scan showing clear fetal spine and cardiac four-chamber view.",
    val cnnConfidenceScore: Double = 0.96,
    val pdfMetadata: PdfMetadata? = PdfMetadata(
        fileName = "Scan_Report_28W.pdf",
        fileSizeMb = 2.4,
        downloadUrl = "https://umbilica.care/reports/pdf/28w_scan.pdf",
        generatedDate = "2026-03-20"
    ),
    val riskAssessment: RiskLevel,
    val recommendations: List<String>,
    val keyMetrics: Map<String, String>,
    val documentUrl: String = "",
    val isAiAnalyzed: Boolean = true
)
