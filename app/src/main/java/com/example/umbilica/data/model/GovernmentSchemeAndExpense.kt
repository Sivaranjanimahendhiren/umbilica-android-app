package com.example.umbilica.data.model

enum class SchemeApplicationStatus {
    ELIGIBLE, APPLIED, APPROVED, DISBURSED, NOT_ELIGIBLE
}

enum class ExpenseCategory {
    PRENATAL_VISIT, MEDICINE, LAB_TEST, HOSPITAL_DEPOSIT, BABY_GEAR, LACTATION_SUPPLIES, OTHER
}

data class GovernmentScheme(
    val id: String,
    val schemeTitle: String,
    val issuingAuthority: String,
    val benefitsSummary: String,
    val eligibilityCriteria: String,
    val financialAssistanceAmount: Double,
    val applicationStatus: SchemeApplicationStatus,
    val officialPortalUrl: String = "",
    val requiredDocuments: List<String> = emptyList()
)

data class ExpenseRecord(
    val id: String,
    val date: String,
    val title: String,
    val category: ExpenseCategory,
    val amount: Double,
    val paymentMethod: String = "Credit Card",
    val receiptUrl: String = "",
    val claimsReimbursed: Boolean = false,
    val notes: String = ""
)
