import Foundation

// MARK: - Mother & Baby Digital Twins
struct MotherProfile: Identifiable {
    let id = UUID()
    var name: String = "Sophia's Mom (Elena)"
    var gestationalAgeWeeks: Int = 12
    var gestationalAgeDays: Int = 2
    var dueDate: String = "October 14, 2026"
    var bloodType: String = "O Positive"
    var prePregnancyWeightKg: Double = 62.5
    var currentWeightKg: Double = 65.2
    var trimester: Int = 1
}

struct BabyProfile: Identifiable {
    let id = UUID()
    var name: String = "Sophia"
    var fruitComparison: String = "Passion Fruit 🍈"
    var lengthCm: Double = 5.4
    var weightGrams: Int = 14.0
    var heartbeatBpm: Int = 158
    var activeMilestone: String = "Fingernails and vocal cords forming!"
}

struct DashboardStory: Identifiable {
    let id = UUID()
    let title: String
    let subtitle: String
    let imageName: String
    let category: String
    let readTime: String
    let content: String
}

// MARK: - Smartwatch Vitals
struct SmartwatchVitals: Identifiable {
    let id = UUID()
    let timestamp: Date = Date()
    var maternalHeartRate: Int = 78
    var fetalHeartRate: Int = 152
    var bloodOxygenSpO2: Int = 98
    var heartRateVariabilityHrv: Int = 62
    var sleepHours: Double = 7.5
    var skinTemperatureCelsius: Double = 36.6
    var stressLevel: String = "Low / Balanced"
}

// MARK: - Healthcare Tools
struct KickLog: Identifiable {
    let id = UUID()
    let date: Date
    let kickCount: Int
    let durationSeconds: Int
    let notes: String
}

struct ContractionLog: Identifiable {
    let id = UUID()
    let startTime: Date
    let durationSeconds: Int
    let intervalSeconds: Int
    let intensity: String // Mild, Moderate, Strong, Severe
    let notes: String
}

enum SafetyStatus: String, Codable {
    case safe = "SAFE"
    case caution = "CAUTION"
    case avoid = "AVOID"
}

struct IsItSafeItem: Identifiable {
    let id = UUID()
    let title: String
    let category: String // Food, Medication, Herb, Activity
    let status: SafetyStatus
    let explanation: String
    let recommendation: String
}

struct BumpieEntry: Identifiable {
    let id = UUID()
    let date: Date
    let gestationalWeek: Int
    let weightKg: Double
    let note: String
    let imageName: String?
}

// MARK: - AI Medical Scan Reports
struct AiMedicalReport: Identifiable {
    let id = UUID()
    let scanDate: Date
    let scanType: String // "12-Week Nuchal Translucency Scan", "20-Week Anomaly Scan"
    let status: String // "Normal", "Requires Follow-up"
    let confidenceScore: Double // e.g. 0.98
    let summary: String
    let findings: [String]
    let ocrExtractedText: String
}

// MARK: - Emergency SOS Profile
struct EmergencyContact: Identifiable {
    let id = UUID()
    let name: String
    let relation: String
    let phoneNumber: String
    let isPrimary: Bool
}

struct HospitalBedDispatch: Identifiable {
    let id = UUID()
    let hospitalName: String
    let distanceKm: Double
    let availableLDRPBeds: Int
    let neonatalNICULevel: String
    let address: String
}

// MARK: - Doctor Connect
struct DoctorAppointment: Identifiable {
    let id = UUID()
    let doctorName: String
    let specialization: String
    let appointmentDate: Date
    let location: String
    let notes: String
}

// MARK: - Mental Wellness
struct MentalWellnessItem: Identifiable {
    let id = UUID()
    let title: String
    let type: String // Meditation, Breathing, Journal
    let durationMinutes: Int
    let description: String
}
