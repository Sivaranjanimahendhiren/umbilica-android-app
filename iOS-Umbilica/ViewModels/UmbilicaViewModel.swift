import Foundation
import SwiftUI
import Combine

class UmbilicaViewModel: ObservableObject {
    @Published var maternalProfile = MotherProfile()
    @Published var babyProfile = BabyProfile()
    @Published var smartwatchVitals = SmartwatchVitals()

    @Published var kickLogs: [KickLog] = [
        KickLog(date: Date().addingTimeInterval(-86400), kickCount: 12, durationSeconds: 450, notes: "Very active after lunch!"),
        KickLog(date: Date().addingTimeInterval(-172800), kickCount: 15, durationSeconds: 520, notes: "Morning kicks.")
    ]

    @Published var contractionLogs: [ContractionLog] = []

    @Published var safetyItems: [IsItSafeItem] = [
        IsItSafeItem(title: "Sushi (Raw Fish)", category: "Food", status: .avoid, explanation: "Risk of Listeria and parasites.", recommendation: "Avoid raw fish; cooked sushi rolls are safe."),
        IsItSafeItem(title: "Coffee / Caffeinated Tea", category: "Food", status: .caution, explanation: "Caffeine intake should be limited.", recommendation: "Keep total caffeine under 200mg per day."),
        IsItSafeItem(title: "Pasteurized Milk & Cheese", category: "Food", status: .safe, explanation: "Fully pasteurized dairy is completely safe.", recommendation: "Enjoy as part of a calcium-rich diet."),
        IsItSafeItem(title: "Paracetamol (Tylenol)", category: "Medication", status: .safe, explanation: "Considered safe for occasional pain/fever relief.", recommendation: "Consult OBGYN if taking frequently."),
        IsItSafeItem(title: "Ibuprofen / Advil", category: "Medication", status: .avoid, explanation: "Unsafe in 3rd trimester and can affect fetal circulation.", recommendation: "Use paracetamol instead."),
        IsItSafeItem(title: "Prenatal Yoga & Walking", category: "Activity", status: .safe, explanation: "Excellent low-impact cardiovascular exercise.", recommendation: "Listen to your body and stay hydrated.")
    ]

    @Published var bumpieEntries: [BumpieEntry] = [
        BumpieEntry(date: Date().addingTimeInterval(-604800 * 4), gestationalWeek: 8, weightKg: 63.1, note: "Little bump starting to show!", imageName: nil),
        BumpieEntry(date: Date().addingTimeInterval(-604800 * 2), gestationalWeek: 10, weightKg: 64.2, note: "Feeling more energetic.", imageName: nil)
    ]

    @Published var aiReports: [AiMedicalReport] = [
        AiMedicalReport(
            scanDate: Date().addingTimeInterval(-86400 * 10),
            scanType: "12-Week Nuchal Translucency & Structural Scan",
            status: "Normal",
            confidenceScore: 0.99,
            summary: "Fetal biometry confirms gestational age of 12 weeks & 2 days. NT measurement 1.4mm (normal range < 2.5mm). Nasal bone present.",
            findings: ["CRL: 54.2mm", "NT: 1.4mm (Normal)", "FHR: 158 bpm", "Anatomy: Intact cranial vault and abdominal wall."],
            ocrExtractedText: "PATIENT: Elena Smith\nGA: 12w 2d\nFHR: 158 BPM\nNT: 1.4mm\nDIAGNOSIS: Low risk for chromosomal anomalies."
        )
    ]

    @Published var emergencyContacts: [EmergencyContact] = [
        EmergencyContact(name: "Marcus Smith", relation: "Spouse", phoneNumber: "+1 (555) 019-2834", isPrimary: true),
        EmergencyContact(name: "Dr. Sarah Jenkins", relation: "Primary OBGYN", phoneNumber: "+1 (555) 984-7621", isPrimary: false),
        EmergencyContact(name: "City General Maternity Ward", relation: "Hospital Dispatch", phoneNumber: "+1 (555) 911-0000", isPrimary: false)
    ]

    @Published var nearbyHospitals: [HospitalBedDispatch] = [
        HospitalBedDispatch(hospitalName: "Metro General Women's Hospital", distanceKm: 2.4, availableLDRPBeds: 6, neonatalNICULevel: "Level IV (Highest)", address: "100 Healthcare Ave, Metro City"),
        HospitalBedDispatch(hospitalName: "St. Jude Maternity & Birth Center", distanceKm: 4.8, availableLDRPBeds: 3, neonatalNICULevel: "Level III", address: "450 Wellness Blvd, Metro City")
    ]

    @Published var appointments: [DoctorAppointment] = [
        DoctorAppointment(doctorName: "Dr. Sarah Jenkins", specialization: "High-Risk OBGYN", appointmentDate: Date().addingTimeInterval(86400 * 7), location: "Suite 402, Women's Health Clinic", notes: "Anatomy scan review and glucose screening test.")
    ]

    @Published var wellnessItems: [MentalWellnessItem] = [
        MentalWellnessItem(title: "Deep Diaphragmatic Labor Breathing", type: "Breathing", durationMinutes: 5, description: "Calming breathing technique for prenatal relaxation and labor prep."),
        MentalWellnessItem(title: "Bonding Meditation with Baby Sophia", type: "Meditation", durationMinutes: 10, description: "Guided visualization connecting with your growing baby."),
        MentalWellnessItem(title: "Evening Gratitude & Sleep Prep", type: "Journal", durationMinutes: 7, description: "Unwind your mind for restorative pregnancy sleep.")
    ]

    @Published var dashboardStories: [DashboardStory] = [
        DashboardStory(title: "Why Passion Fruit Size Matters", subtitle: "Week 12 development milestone", imageName: "leaf.fill", category: "Baby Growth", readTime: "3 min read", content: "At 12 weeks, baby's reflexes are kicking in! Tiny fingers can curl and mouth movements are frequent."),
        DashboardStory(title: "Nutrition Guide for Trimester 1", subtitle: "Essential vitamins & folic acid", imageName: "fork.knife", category: "Nutrition", readTime: "5 min read", content: "Folic acid and iron are crucial during early embryonic development. Focus on leafy greens, lentils, and fortified grains."),
        DashboardStory(title: "Managing Morning Sickness", subtitle: "Tips from expert midwives", imageName: "heart.fill", category: "Wellness", readTime: "4 min read", content: "Eating small, frequent protein-rich meals and drinking ginger tea can significantly reduce nausea.")
    ]

    // Kick Tracker live state
    @Published var isTrackingKicks = false
    @Published var currentKickCount = 0
    @Published var kickSessionStartTime: Date? = nil

    // Contraction Timer live state
    @Published var isContractionActive = false
    @Published var currentContractionStart: Date? = nil
    @Published var selectedContractionIntensity: String = "Moderate"

    func adjustGestationalDays(_ delta: Int) {
        maternalProfile.gestationalAgeDays += delta
        if maternalProfile.gestationalAgeDays >= 7 {
            maternalProfile.gestationalAgeWeeks += 1
            maternalProfile.gestationalAgeDays = 0
        } else if maternalProfile.gestationalAgeDays < 0 {
            maternalProfile.gestationalAgeWeeks -= 1
            maternalProfile.gestationalAgeDays = 6
        }
    }

    func startKickSession() {
        isTrackingKicks = true
        currentKickCount = 0
        kickSessionStartTime = Date()
    }

    func recordKick() {
        guard isTrackingKicks else { return }
        currentKickCount += 1
    }

    func finishKickSession(notes: String) {
        guard let startTime = kickSessionStartTime else { return }
        let duration = Int(Date().timeIntervalSince(startTime))
        let log = KickLog(date: Date(), kickCount: currentKickCount, durationSeconds: duration, notes: notes)
        kickLogs.insert(log, at: 0)
        isTrackingKicks = false
        kickSessionStartTime = nil
    }

    func toggleContraction() {
        if isContractionActive {
            // End contraction
            guard let startTime = currentContractionStart else { return }
            let duration = Int(Date().timeIntervalSince(startTime))
            let lastLog = contractionLogs.first
            let interval = lastLog != nil ? Int(startTime.timeIntervalSince(lastLog!.startTime)) : 300
            let log = ContractionLog(startTime: startTime, durationSeconds: duration, intervalSeconds: interval, intensity: selectedContractionIntensity, notes: "Recorded via SwiftUI timer")
            contractionLogs.insert(log, at: 0)
            isContractionActive = false
            currentContractionStart = nil
        } else {
            // Start contraction
            isContractionActive = true
            currentContractionStart = Date()
        }
    }

    func addBumpie(weight: Double, note: String) {
        let entry = BumpieEntry(date: Date(), gestationalWeek: maternalProfile.gestationalAgeWeeks, weightKg: weight, note: note, imageName: nil)
        bumpieEntries.insert(entry, at: 0)
        maternalProfile.currentWeightKg = weight
    }
}
