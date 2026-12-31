package com.example.umbilica.data.repository

import com.example.umbilica.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

interface UmbilicaRepository {
    val maternalProfile: StateFlow<MaternalProfile>
    val babyProfile: StateFlow<BabyProfile>
    val digitalTwin: StateFlow<MotherBabyDigitalTwin>
    val vitals: StateFlow<SmartwatchVitals>
    val vitalHistory: StateFlow<List<VitalHistoryPoint>>
    val medicalReports: StateFlow<List<MedicalScanReport>>
    val doctors: StateFlow<List<Doctor>>
    val appointments: StateFlow<List<Appointment>>
    val emergencyContacts: StateFlow<List<EmergencyContact>>
    val sosState: StateFlow<SosState>
    val moodLogs: StateFlow<List<MoodLog>>
    val wellnessRoutines: StateFlow<List<WellnessRoutine>>
    val babyMilestones: StateFlow<List<BabyMilestone>>

    // Healthcare Tools & Features Streams
    val kickLogs: StateFlow<List<KickLog>>
    val contractionLogs: StateFlow<List<ContractionLog>>
    val bumpieEntries: StateFlow<List<BumpieEntry>>
    val isItSafeEntries: StateFlow<List<IsItSafeEntry>>
    val symptomLogs: StateFlow<List<SymptomLog>>
    val birthPreferences: StateFlow<BirthPreferences>
    val careGaps: StateFlow<List<CareGap>>
    val breastfeedingLogs: StateFlow<List<BreastfeedingLog>>
    val postpartumRecoveryLogs: StateFlow<List<PostpartumRecoveryLog>>
    val documentVaultItems: StateFlow<List<DocumentVaultItem>>
    val hospitalNetworkItems: StateFlow<List<HospitalNetworkItem>>
    val governmentSchemes: StateFlow<List<GovernmentScheme>>
    val expenseRecords: StateFlow<List<ExpenseRecord>>
    val calendarEvents: StateFlow<List<CalendarEvent>>
    val dashboardStories: StateFlow<List<DashboardStory>>

    // State Modification Methods
    fun updateMaternalProfile(profile: MaternalProfile)
    fun updateBabyProfile(profile: BabyProfile)
    fun updateDigitalTwin(twin: MotherBabyDigitalTwin)
    fun adjustGestationalDays(deltaDays: Int)
    fun addCalendarEvent(event: CalendarEvent)
    fun refreshVitals()
    fun triggerSos()
    fun cancelSos()
    fun addEmergencyContact(contact: EmergencyContact)
    fun deleteEmergencyContact(contactId: String)
    fun addMedicalReport(report: MedicalScanReport)
    fun bookAppointment(doctorId: String, date: String, slot: String, type: AppointmentType): Appointment
    fun cancelAppointment(appointmentId: String)
    fun logMood(moodLog: MoodLog)
    fun toggleRoutineCompletion(routineId: String)
    fun toggleMilestoneAchieved(milestoneId: String)

    // Healthcare Tools Modification Methods
    fun logKick(kickLog: KickLog)
    fun logKick(count: Int = 1, durationSeconds: Int = 0, notes: String = "")
    fun addContraction(contractionLog: ContractionLog)
    fun addBumpie(bumpie: BumpieEntry)
    fun toggleIsItSafeFavorite(entryId: String)
    fun addSymptomLog(symptomLog: SymptomLog)
    fun updateBirthPreferences(preferences: BirthPreferences)
    fun addBreastfeedingLog(log: BreastfeedingLog)
    fun addPostpartumRecoveryLog(log: PostpartumRecoveryLog)
    fun resolveCareGap(careGapId: String)
    fun addMedicalDocument(document: DocumentVaultItem)
    fun addExpenseRecord(expense: ExpenseRecord)
    fun updateGovernmentSchemeStatus(schemeId: String, status: SchemeApplicationStatus)
}

class UmbilicaRepositoryImpl : UmbilicaRepository {

    private val _maternalProfile = MutableStateFlow(
        MaternalProfile(
            id = "mother_1",
            fullName = "Mary Elizabeth",
            age = 28,
            gestationalAgeWeeks = 12,
            gestationalAgeDays = 2,
            dueDate = "2025-09-04",
            bloodType = "O+",
            riskStatus = RiskLevel.LOW,
            primaryObstetrician = "Dr. Elena Vance, MD",
            hospitalName = "St. Jude Women's & Children's Hospital",
            weightKg = 61.2,
            startingWeightKg = 59.0,
            heightCm = 165.0,
            medicalNotes = "1st Trimester. Healthy progress.",
            emergencyContactName = "Marcus Ray (Husband)",
            emergencyContactPhone = "+1 (555) 234-5678"
        )
    )
    override val maternalProfile: StateFlow<MaternalProfile> = _maternalProfile.asStateFlow()

    private val _babyProfile = MutableStateFlow(
        BabyProfile(
            id = "baby_1",
            name = "Sophia",
            birthDate = "2025-09-04",
            isBorn = false,
            currentGestationalWeek = 12,
            estimatedWeightGrams = 58,
            estimatedLengthCm = 5.4,
            fruitComparison = "Lime 🍋",
            gender = "Female",
            bloodType = "O+",
            allergies = listOf("None reported"),
            pediatricianName = "Dr. Robert Chen, MD"
        )
    )
    override val babyProfile: StateFlow<BabyProfile> = _babyProfile.asStateFlow()

    private val _digitalTwin = MutableStateFlow(
        MotherBabyDigitalTwin(
            maternalId = "mother_1",
            babyId = "baby_1",
            gestationalWeek = 12,
            daysToGo = 196,
            babySizeComparison = "Lime 🍋",
            babySizeDescription = "Sophia is about 5.4 cm long and weighs around 58 grams.",
            growthStats = GrowthStats(
                fetalWeightGrams = 58,
                fetalLengthCm = 5.4,
                headCircumferenceMm = 70.0,
                abdominalCircumferenceMm = 62.0,
                femurLengthMm = 9.5,
                growthPercentile = 50
            )
        )
    )
    override val digitalTwin: StateFlow<MotherBabyDigitalTwin> = _digitalTwin.asStateFlow()

    private val _vitals = MutableStateFlow(
        SmartwatchVitals(
            heartRateBpm = 74,
            restingHeartRateBpm = 68,
            hrvMs = 55,
            bloodPressureSystolic = 118,
            bloodPressureDiastolic = 78,
            bloodOxygenSpo2 = 98,
            bodyTempCelsius = 36.8,
            fetalHeartRateBpm = 142,
            respiratoryRateBrpm = 16,
            stressLevel = 22,
            stepCount = 5420,
            sleepHours = 7.5,
            sleepStages = SleepStageBreakdown(deepSleepMinutes = 120, remSleepMinutes = 90, lightSleepMinutes = 210, awakeMinutes = 30),
            lastUpdatedTime = "Just now",
            deviceConnected = true,
            deviceBatteryPercent = 88,
            isAlertActive = false,
            alertMessage = null
        )
    )
    override val vitals: StateFlow<SmartwatchVitals> = _vitals.asStateFlow()

    private val _vitalHistory = MutableStateFlow(
        listOf(
            VitalHistoryPoint("06:00 AM", motherHeartRate = 68, fetalHeartRate = 138, bloodPressureSystolic = 114, bloodPressureDiastolic = 74, spo2 = 99, hrvMs = 58, respiratoryRate = 15),
            VitalHistoryPoint("09:00 AM", motherHeartRate = 75, fetalHeartRate = 144, bloodPressureSystolic = 118, bloodPressureDiastolic = 76, spo2 = 98, hrvMs = 52, respiratoryRate = 16),
            VitalHistoryPoint("12:00 PM", motherHeartRate = 82, fetalHeartRate = 146, bloodPressureSystolic = 122, bloodPressureDiastolic = 80, spo2 = 98, hrvMs = 48, respiratoryRate = 17),
            VitalHistoryPoint("03:00 PM", motherHeartRate = 76, fetalHeartRate = 140, bloodPressureSystolic = 116, bloodPressureDiastolic = 75, spo2 = 99, hrvMs = 55, respiratoryRate = 16),
            VitalHistoryPoint("06:00 PM", motherHeartRate = 74, fetalHeartRate = 142, bloodPressureSystolic = 118, bloodPressureDiastolic = 78, spo2 = 98, hrvMs = 56, respiratoryRate = 16),
            VitalHistoryPoint("09:00 PM", motherHeartRate = 71, fetalHeartRate = 139, bloodPressureSystolic = 115, bloodPressureDiastolic = 74, spo2 = 99, hrvMs = 60, respiratoryRate = 15)
        )
    )
    override val vitalHistory: StateFlow<List<VitalHistoryPoint>> = _vitalHistory.asStateFlow()

    private val _medicalReports = MutableStateFlow(
        listOf(
            MedicalScanReport(
                id = "rep_1",
                title = "28-Week Growth & Fetal Doppler Ultrasound",
                category = ScanCategory.ULTRASOUND,
                date = "2026-03-20",
                doctorName = "Dr. Elena Vance, MD",
                facilityName = "St. Jude Imaging Center",
                summary = "Single live intrauterine fetus in cephalic presentation. Normal amniotic fluid volume and active fetal movements observed.",
                aiFindings = listOf(
                    "Fetal Heart Rate is stable at 142 bpm (Normal range: 120-160 bpm)",
                    "Estimated Fetal Weight: 1,150g (54th percentile for 28 weeks)",
                    "Placenta position: Posterior, Grade 1, well clear of internal os",
                    "Amniotic Fluid Index (AFI): 14.2 cm (Optimal range)"
                ),
                ocrFindings = listOf(
                    "BPD: 71.2mm", "FL: 52.4mm", "AC: 238.1mm", "EFW: 1150g", "GA: 28w2d"
                ),
                scanImageSummary = "Clear high-contrast 2D/4D ultrasound snapshot displaying four-chamber cardiac view and intact posterior placenta.",
                cnnConfidenceScore = 0.98,
                pdfMetadata = PdfMetadata(
                    fileName = "28W_Ultrasound_Report.pdf",
                    fileSizeMb = 2.4,
                    downloadUrl = "https://umbilica.care/reports/pdf/28w_scan.pdf",
                    generatedDate = "2026-03-20"
                ),
                riskAssessment = RiskLevel.LOW,
                recommendations = listOf(
                    "Continue daily prenatal vitamins & oral iron supplement",
                    "Maintain routine fetal kick counts (target: at least 10 movements in 2 hours)",
                    "Schedule 32-week routine growth ultrasound"
                ),
                keyMetrics = mapOf(
                    "BPD (Biparietal Diameter)" to "71.2 mm",
                    "FL (Femur Length)" to "52.4 mm",
                    "AC (Abdominal Circumference)" to "238.1 mm",
                    "Fetal Heart Rate" to "142 bpm",
                    "Amniotic Fluid Index" to "14.2 cm"
                )
            ),
            MedicalScanReport(
                id = "rep_2",
                title = "Comprehensive 3rd Trimester Blood Panel",
                category = ScanCategory.BLOOD_WORK,
                date = "2026-03-15",
                doctorName = "Dr. Elena Vance, MD",
                facilityName = "St. Jude Medical Diagnostics",
                summary = "Complete blood count and metabolic panel. Shows mild iron deficiency anemia typical for 3rd trimester.",
                aiFindings = listOf(
                    "Hemoglobin: 11.2 g/dL (Mildly low, typical physiological anemia of pregnancy)",
                    "Platelet Count: 245,000 /µL (Normal)",
                    "Serum Ferritin: 18 ng/mL (Requires iron supplementation)",
                    "Blood Glucose (Fasting): 84 mg/dL (Normal)"
                ),
                ocrFindings = listOf(
                    "HGB: 11.2", "HCT: 33.5%", "WBC: 9.4", "PLT: 245K", "FERRITIN: 18"
                ),
                scanImageSummary = "Automated hematology analyzer lab printout scanned with 99% text OCR clarity.",
                cnnConfidenceScore = 0.95,
                pdfMetadata = PdfMetadata(
                    fileName = "Blood_Panel_3rdTrimester.pdf",
                    fileSizeMb = 1.1,
                    downloadUrl = "https://umbilica.care/reports/pdf/blood_panel.pdf",
                    generatedDate = "2026-03-15"
                ),
                riskAssessment = RiskLevel.LOW,
                recommendations = listOf(
                    "Increase dietary iron (spinach, lentils, lean protein) with Vitamin C",
                    "Take Iron 65mg daily with orange juice to enhance absorption"
                ),
                keyMetrics = mapOf(
                    "Hemoglobin" to "11.2 g/dL",
                    "Hematocrit" to "33.5 %",
                    "WBC Count" to "9.4 x10^3/µL",
                    "Platelets" to "245,000 /µL"
                )
            ),
            MedicalScanReport(
                id = "rep_3",
                title = "Non-Invasive Prenatal Test (NIPT) Cell-Free DNA Screen",
                category = ScanCategory.GENETIC_NIPT,
                date = "2025-12-10",
                doctorName = "Dr. Sarah Jenkins, MD",
                facilityName = "GenomiCare Diagnostic Lab",
                summary = "Screening for common chromosomal aneuploidies. High fetal fraction observed with low probability results across all tested chromosomes.",
                aiFindings = listOf(
                    "Trisomy 21 (Down Syndrome): Low Risk (< 1 in 10,000)",
                    "Trisomy 18 (Edwards Syndrome): Low Risk (< 1 in 10,000)",
                    "Trisomy 13 (Patau Syndrome): Low Risk (< 1 in 10,000)",
                    "Fetal Fraction: 11.8% (Excellent sample quality)"
                ),
                ocrFindings = listOf(
                    "T21: LOW RISK", "T18: LOW RISK", "T13: LOW RISK", "FF: 11.8%"
                ),
                scanImageSummary = "High-throughput DNA sequencing genomic report verified by certified clinical geneticist.",
                cnnConfidenceScore = 0.99,
                pdfMetadata = PdfMetadata(
                    fileName = "NIPT_Genomic_Screen.pdf",
                    fileSizeMb = 3.2,
                    downloadUrl = "https://umbilica.care/reports/pdf/nipt.pdf",
                    generatedDate = "2025-12-10"
                ),
                riskAssessment = RiskLevel.LOW,
                recommendations = listOf(
                    "Standard prenatal care routine continued",
                    "No diagnostic invasive procedure indicated"
                ),
                keyMetrics = mapOf(
                    "Fetal Fraction" to "11.8%",
                    "T21 Risk Result" to "Low Risk",
                    "Fetal Gender" to "Female (XX)"
                )
            )
        )
    )
    override val medicalReports: StateFlow<List<MedicalScanReport>> = _medicalReports.asStateFlow()

    private val _doctors = MutableStateFlow(
        listOf(
            Doctor(
                id = "doc_1",
                name = "Dr. Elena Vance",
                title = "MD, FACOG",
                specialty = "Obstetrics & Maternal-Fetal Medicine",
                hospital = "St. Jude Women's & Children's Hospital",
                rating = 4.9,
                reviewCount = 128,
                experienceYears = 14,
                consultationFeeDollars = 150.0,
                bio = "Dr. Vance is a board-certified Senior Obstetrician specializing in high-risk pregnancy care, fetal doppler scans, and personalized birth planning.",
                availableSlots = listOf("09:00 AM", "11:30 AM", "02:00 PM", "04:30 PM"),
                isEmergencyAvailable = true
            ),
            Doctor(
                id = "doc_2",
                name = "Dr. Robert Chen",
                title = "MD, FAAP",
                specialty = "Pediatrics & Newborn Care",
                hospital = "St. Jude Children's Wellness Center",
                rating = 4.8,
                reviewCount = 94,
                experienceYears = 11,
                consultationFeeDollars = 120.0,
                bio = "Dr. Chen is a leading pediatrician dedicated to newborn developmental tracking, infant nutrition, and early milestone checks.",
                availableSlots = listOf("10:00 AM", "01:00 PM", "03:30 PM"),
                isEmergencyAvailable = true
            ),
            Doctor(
                id = "doc_3",
                name = "Dr. Amara Okafor",
                title = "MD, PMH-C",
                specialty = "Perinatal & Maternal Mental Health",
                hospital = "Mindful Motherhood Institute",
                rating = 5.0,
                reviewCount = 76,
                experienceYears = 9,
                consultationFeeDollars = 135.0,
                bio = "Dr. Okafor focuses on postpartum mood disorder prevention, stress reduction, and mental wellness routines for expecting mothers.",
                availableSlots = listOf("08:30 AM", "12:00 PM", "05:00 PM"),
                isEmergencyAvailable = false
            ),
            Doctor(
                id = "doc_4",
                name = "Dr. Sarah Jenkins",
                title = "MD, PhD",
                specialty = "Reproductive Genetics & NIPT Specialist",
                hospital = "GenomiCare Maternal Health Center",
                rating = 4.9,
                reviewCount = 62,
                experienceYears = 16,
                consultationFeeDollars = 175.0,
                bio = "Expert in fetal genetics, advanced NIPT screens, and prenatal counseling.",
                availableSlots = listOf("11:00 AM", "03:00 PM"),
                isEmergencyAvailable = false
            )
        )
    )
    override val doctors: StateFlow<List<Doctor>> = _doctors.asStateFlow()

    private val _appointments = MutableStateFlow(
        listOf(
            Appointment(
                id = "app_1",
                doctorId = "doc_1",
                doctorName = "Dr. Elena Vance",
                specialty = "Obstetrics & Maternal-Fetal Medicine",
                appointmentDate = "2026-04-02",
                appointmentTimeSlot = "10:00 AM",
                type = AppointmentType.IN_PERSON,
                status = AppointmentStatus.UPCOMING,
                notes = "Routine 30-week prenatal checkup and blood pressure check."
            ),
            Appointment(
                id = "app_2",
                doctorId = "doc_3",
                doctorName = "Dr. Amara Okafor",
                specialty = "Perinatal & Maternal Mental Health",
                appointmentDate = "2026-04-10",
                appointmentTimeSlot = "02:00 PM",
                type = AppointmentType.VIDEO_CALL,
                status = AppointmentStatus.UPCOMING,
                meetingLink = "https://umbilica.care/telehealth/v-3891",
                notes = "Virtual consultation for 3rd trimester sleep & anxiety management."
            ),
            Appointment(
                id = "app_3",
                doctorId = "doc_1",
                doctorName = "Dr. Elena Vance",
                specialty = "Obstetrics & Maternal-Fetal Medicine",
                appointmentDate = "2026-03-20",
                appointmentTimeSlot = "09:00 AM",
                type = AppointmentType.IN_PERSON,
                status = AppointmentStatus.COMPLETED,
                notes = "28-Week Growth ultrasound completed successfully."
            )
        )
    )
    override val appointments: StateFlow<List<Appointment>> = _appointments.asStateFlow()

    private val _emergencyContacts = MutableStateFlow(
        listOf(
            EmergencyContact(
                id = "em_1",
                name = "Marcus Ray",
                relationship = "Husband",
                phoneNumber = "+1 (555) 234-5678",
                isPrimary = true,
                notifyOnSos = true
            ),
            EmergencyContact(
                id = "em_2",
                name = "Dr. Elena Vance (OB/GYN Clinic)",
                relationship = "Primary Doctor",
                phoneNumber = "+1 (555) 987-6543",
                isPrimary = false,
                notifyOnSos = true
            ),
            EmergencyContact(
                id = "em_3",
                name = "Eleanor Ray",
                relationship = "Mother",
                phoneNumber = "+1 (555) 876-5432",
                isPrimary = false,
                notifyOnSos = true
            )
        )
    )
    override val emergencyContacts: StateFlow<List<EmergencyContact>> = _emergencyContacts.asStateFlow()

    private val _sosState = MutableStateFlow(SosState())
    override val sosState: StateFlow<SosState> = _sosState.asStateFlow()

    private val _moodLogs = MutableStateFlow(
        listOf(
            MoodLog(
                id = "mood_1",
                date = "Today, 08:30 AM",
                moodScore = 4,
                moodLabel = "Calm & Hopeful",
                selectedFeelings = listOf("Grateful", "Relaxed", "Energetic"),
                journalNotes = "Baby was active after breakfast! Enjoyed morning tea and 10 minutes of deep breathing."
            ),
            MoodLog(
                id = "mood_2",
                date = "Yesterday",
                moodScore = 3,
                moodLabel = "Mildly Tired",
                selectedFeelings = listOf("Fatigued", "Back Ache"),
                journalNotes = "Difficulty sleeping due to lower back discomfort. Took a warm bath in the evening."
            ),
            MoodLog(
                id = "mood_3",
                date = "2 days ago",
                moodScore = 5,
                moodLabel = "Joyful & Energetic",
                selectedFeelings = listOf("Happy", "Loved", "Motivated"),
                journalNotes = "Had a wonderful appointment with Dr. Vance. Baby's ultrasound looked great!"
            )
        )
    )
    override val moodLogs: StateFlow<List<MoodLog>> = _moodLogs.asStateFlow()

    private val _wellnessRoutines = MutableStateFlow(
        listOf(
            WellnessRoutine(
                id = "w_1",
                title = "10-Min Prenatal Diaphragmatic Breathing",
                category = RoutineCategory.BREATHING,
                durationMinutes = 10,
                description = "Slow, rhythmic breathing to increase oxygenation and reduce cortisol for mother and baby.",
                iconIdentifier = "air",
                isCompletedToday = true
            ),
            WellnessRoutine(
                id = "w_2",
                title = "Gentle Pelvic Floor & Back Release Stretch",
                category = RoutineCategory.PRENATAL_STRETCH,
                durationMinutes = 15,
                description = "Targeted stretches relieving pregnancy lumbar tension and promoting optimal pelvic alignment.",
                iconIdentifier = "self_improvement",
                isCompletedToday = false
            ),
            WellnessRoutine(
                id = "w_3",
                title = "Maternal Evening Guided Meditation",
                category = RoutineCategory.MEDITATION,
                durationMinutes = 12,
                description = "Calming visualization connecting with baby's heartbeat before sleep.",
                iconIdentifier = "spa",
                isCompletedToday = false
            ),
            WellnessRoutine(
                id = "w_4",
                title = "Positive Birth & Trust Affirmations",
                category = RoutineCategory.AFFIRMATION,
                durationMinutes = 5,
                description = "Empowering mental statements building confidence for labor and delivery.",
                iconIdentifier = "favorite",
                isCompletedToday = true
            ),
            WellnessRoutine(
                id = "w_5",
                title = "Postnatal Gentle Core & Pelvic Recovery",
                category = RoutineCategory.POSTNATAL_YOGA,
                durationMinutes = 20,
                description = "Safe post-birth recovery exercises tailored for initial weeks postpartum.",
                iconIdentifier = "fitness_center",
                isCompletedToday = false
            )
        )
    )
    override val wellnessRoutines: StateFlow<List<WellnessRoutine>> = _wellnessRoutines.asStateFlow()

    private val _babyMilestones = MutableStateFlow(
        listOf(
            BabyMilestone(
                id = "m_1",
                title = "Responds to Familiar Voices & Sounds",
                description = "Turns head or startles in response to mother's voice and calming lullabies.",
                category = MilestoneCategory.SOCIAL,
                expectedMonthRange = "0-1 Month",
                isAchieved = true,
                achievementDate = "2026-01-10",
                parentingTip = "Talk, sing, and read aloud to your newborn daily to build early bonding."
            ),
            BabyMilestone(
                id = "m_2",
                title = "Tracks Objects & High-Contrast Visuals",
                description = "Follows slow moving black-and-white toys or faces across field of vision.",
                category = MilestoneCategory.COGNITIVE,
                expectedMonthRange = "1-2 Months",
                isAchieved = true,
                achievementDate = "2026-02-04",
                parentingTip = "Use black-and-white contrast cards 8-12 inches from baby's face."
            ),
            BabyMilestone(
                id = "m_3",
                title = "Lifts Head 45 Degrees During Tummy Time",
                description = "Pushes up on arms while lying on belly and briefly holds head steady.",
                category = MilestoneCategory.MOTOR,
                expectedMonthRange = "2-3 Months",
                isAchieved = true,
                achievementDate = "2026-03-01",
                parentingTip = "Aim for 3-5 minute tummy time sessions 3 times a day."
            ),
            BabyMilestone(
                id = "m_4",
                title = "Social Smile & Cooing Vowel Sounds",
                description = "Smiles intentionally at parents and makes sweet 'ooh' and 'aah' vocalizations.",
                category = MilestoneCategory.LANGUAGE,
                expectedMonthRange = "2-3 Months",
                isAchieved = true,
                achievementDate = "2026-03-12",
                parentingTip = "Pause and mimic baby's sounds to encourage turn-taking conversation."
            )
        )
    )
    override val babyMilestones: StateFlow<List<BabyMilestone>> = _babyMilestones.asStateFlow()

    // Healthcare Tools Feature Streams Implementation
    private val _kickLogs = MutableStateFlow(
        listOf(
            KickLog("k_1", "Today, 10:15 AM", kickCount = 10, durationSeconds = 720, notes = "Active session after orange juice"),
            KickLog("k_2", "Yesterday, 09:30 PM", kickCount = 12, durationSeconds = 900, notes = "Strong kicks while resting on left side")
        )
    )
    override val kickLogs: StateFlow<List<KickLog>> = _kickLogs.asStateFlow()

    private val _contractionLogs = MutableStateFlow(
        listOf(
            ContractionLog("c_1", "10:00 AM", "10:01 AM", durationSeconds = 60, intervalSeconds = 600, intensity = "Mild", notes = "Braxton Hicks contraction"),
            ContractionLog("c_2", "10:10 AM", "10:11 AM", durationSeconds = 55, intervalSeconds = 600, intensity = "Mild", notes = "Tightening sensation")
        )
    )
    override val contractionLogs: StateFlow<List<ContractionLog>> = _contractionLogs.asStateFlow()

    private val _bumpieEntries = MutableStateFlow(
        listOf(
            BumpieEntry("b_1", "2026-03-22", gestationalWeek = 28, photoUrl = "", note = "28 Weeks bump pic! Feeling baby kick regularly.", weightKg = 65.5),
            BumpieEntry("b_2", "2026-03-08", gestationalWeek = 26, photoUrl = "", note = "26 Weeks check-in. Belly popping!", weightKg = 64.2)
        )
    )
    override val bumpieEntries: StateFlow<List<BumpieEntry>> = _bumpieEntries.asStateFlow()

    private val _isItSafeEntries = MutableStateFlow(
        listOf(
            IsItSafeEntry(
                id = "s_1",
                itemTitle = "Sushi & Raw Fish",
                safetyStatus = SafetyStatus.UNSAFE,
                category = SafetyCategory.FOOD,
                guidance = "Avoid raw or undercooked fish due to parasite & bacteria risk. Cooked sushi with low-mercury fish is safe.",
                evidenceSummary = "CDC and ACOG recommend avoiding raw fish in pregnancy.",
                isFavorite = true
            ),
            IsItSafeEntry(
                id = "s_2",
                itemTitle = "Acetaminophen (Tylenol)",
                safetyStatus = SafetyStatus.SAFE,
                category = SafetyCategory.MEDICINE,
                guidance = "Generally considered safe for mild pain/fever relief in pregnancy when used as directed.",
                evidenceSummary = "Widely accepted first-line analgesic during all trimesters.",
                isFavorite = true
            ),
            IsItSafeEntry(
                id = "s_3",
                itemTitle = "Ibuprofen (Advil/Motrin)",
                safetyStatus = SafetyStatus.UNSAFE,
                category = SafetyCategory.MEDICINE,
                guidance = "Avoid in 3rd trimester (after 20 weeks) due to risk of fetal kidney problems & premature closure of ductus arteriosus.",
                evidenceSummary = "FDA Drug Safety Communication 2020.",
                isFavorite = false
            ),
            IsItSafeEntry(
                id = "s_4",
                itemTitle = "Coffee & Caffeine (< 200mg/day)",
                safetyStatus = SafetyStatus.CAUTION,
                category = SafetyCategory.FOOD,
                guidance = "Limit to 200mg caffeine daily (approx 1-2 standard cups of coffee).",
                evidenceSummary = "ACOG guidelines 2020.",
                isFavorite = true
            ),
            IsItSafeEntry(
                id = "s_5",
                itemTitle = "Prenatal Yoga & Light Exercise",
                safetyStatus = SafetyStatus.SAFE,
                category = SafetyCategory.EXERCISE,
                guidance = "Highly recommended! Improves circulation, pelvic strength, and mood.",
                evidenceSummary = "ACOG guidelines support 150 mins weekly moderate exercise.",
                isFavorite = false
            )
        )
    )
    override val isItSafeEntries: StateFlow<List<IsItSafeEntry>> = _isItSafeEntries.asStateFlow()

    private val _symptomLogs = MutableStateFlow(
        listOf(
            SymptomLog("sym_1", "Today, 02:00 PM", "Lower Back Pain", severity = 3, category = SymptomCategory.MUSCULOSKELETAL, notes = "Relieved by warm compress"),
            SymptomLog("sym_2", "Yesterday, 07:30 PM", "Heartburn / Acid Reflux", severity = 2, category = SymptomCategory.DIGESTIVE, notes = "After dinner, drank warm milk")
        )
    )
    override val symptomLogs: StateFlow<List<SymptomLog>> = _symptomLogs.asStateFlow()

    private val _birthPreferences = MutableStateFlow(BirthPreferences())
    override val birthPreferences: StateFlow<BirthPreferences> = _birthPreferences.asStateFlow()

    private val _careGaps = MutableStateFlow(
        listOf(
            CareGap("cg_1", "Third Trimester Tdap Vaccination Due", CareGapCategory.VACCINATION, CareGapUrgency.HIGH, "Schedule Tdap vaccine with Dr. Vance between weeks 27-36", isResolved = false, dueDate = "2026-04-05", clinicalReasoning = "Transfers protective antibodies against pertussis to newborn."),
            CareGap("cg_2", "32-Week Growth Ultrasound Scan", CareGapCategory.ULTRASOUND, CareGapUrgency.MEDIUM, "Book appointment for 32-week fetal growth and doppler assessment", isResolved = false, dueDate = "2026-04-20", clinicalReasoning = "Monitors fetal growth trajectory and placental function."),
            CareGap("cg_3", "Dental Hygiene & Cleaning Checkup", CareGapCategory.DENTAL_CHECKUP, CareGapUrgency.LOW, "Complete routine dental clean to prevent pregnancy gingivitis", isResolved = true, dueDate = "2026-03-01", resolutionDate = "2026-02-28", clinicalReasoning = "Hormonal changes increase risk of periodontal disease.")
        )
    )
    override val careGaps: StateFlow<List<CareGap>> = _careGaps.asStateFlow()

    private val _breastfeedingLogs = MutableStateFlow(
        listOf(
            BreastfeedingLog("bf_1", "Today, 09:00 AM", sessionDurationMinutes = 20, breastSide = BreastSide.BOTH, pumpVolumeMl = 120, milkStorageLocation = MilkStorageLocation.FRIDGE, notes = "Good latch, pumped extra 120ml after morning feed."),
            BreastfeedingLog("bf_2", "Today, 06:00 AM", sessionDurationMinutes = 15, breastSide = BreastSide.LEFT, pumpVolumeMl = 0, milkStorageLocation = MilkStorageLocation.FEEDING_NOW, notes = "Direct nursing session.")
        )
    )
    override val breastfeedingLogs: StateFlow<List<BreastfeedingLog>> = _breastfeedingLogs.asStateFlow()

    private val _postpartumRecoveryLogs = MutableStateFlow(
        listOf(
            PostpartumRecoveryLog("pp_1", "2026-03-24", daysPostpartum = 14, deliveryType = DeliveryType.VAGINAL, painScore = 2, pelvicFloorProgress = 4, mentalScore = 4, lochiaStatus = "Light pink discharge", surgicalSiteCondition = "Intact & healing well", notes = "Completed daily Kegel reps and light walking.")
        )
    )
    override val postpartumRecoveryLogs: StateFlow<List<PostpartumRecoveryLog>> = _postpartumRecoveryLogs.asStateFlow()

    private val _documentVaultItems = MutableStateFlow(
        listOf(
            DocumentVaultItem("doc_v1", "28-Week Growth Ultrasound PDF Report", DocumentCategory.ULTRASOUND_SCAN, "2026-03-20", "PDF", aiSummaryPdfLink = "https://umbilica.care/docs/summary_28w.pdf", fileSizeMb = 2.4, isConfidential = true),
            DocumentVaultItem("doc_v2", "Comprehensive Blood Work & Iron Panel", DocumentCategory.LAB_RESULT, "2026-03-15", "PDF", aiSummaryPdfLink = "https://umbilica.care/docs/summary_blood.pdf", fileSizeMb = 1.1, isConfidential = true),
            DocumentVaultItem("doc_v3", "Prenatal Health Insurance Policy Card", DocumentCategory.INSURANCE, "2026-01-10", "JPG", aiSummaryPdfLink = "", fileSizeMb = 0.8, isConfidential = true)
        )
    )
    override val documentVaultItems: StateFlow<List<DocumentVaultItem>> = _documentVaultItems.asStateFlow()

    private val _hospitalNetworkItems = MutableStateFlow(
        listOf(
            HospitalNetworkItem("hosp_1", "St. Jude Women's & Children's Hospital", "124 Maternal Health Way, San Francisco, CA", distanceKm = 3.2, maternityBedAvailability = BedAvailabilityStatus.AVAILABLE, availableMaternityBeds = 14, icuBedsAvailable = 5, bloodBankStatus = BloodBankStatus.STOCKED, ambulanceContact = "+1 (555) 911-0001", emergencyPhone = "+1 (555) 321-4321", rating = 4.9),
            HospitalNetworkItem("hosp_2", "University Perinatal Medical Center", "890 Medical Heights Blvd, San Francisco, CA", distanceKm = 7.5, maternityBedAvailability = BedAvailabilityStatus.LIMITED, availableMaternityBeds = 3, icuBedsAvailable = 2, bloodBankStatus = BloodBankStatus.STOCKED, ambulanceContact = "+1 (555) 911-0002", emergencyPhone = "+1 (555) 432-5432", rating = 4.7)
        )
    )
    override val hospitalNetworkItems: StateFlow<List<HospitalNetworkItem>> = _hospitalNetworkItems.asStateFlow()

    private val _governmentSchemes = MutableStateFlow(
        listOf(
            GovernmentScheme("gov_1", "National Maternal Health Benefit & Nutrition Assistance", "U.S. Dept of Health & Human Services", "Provides up to $1,500 financial benefit for prenatal checkups, nutritional supplements, and newborn essentials.", "Pregnant mothers residing in registered states with valid prenatal registration.", financialAssistanceAmount = 1500.0, applicationStatus = SchemeApplicationStatus.APPROVED, officialPortalUrl = "https://maternalhealth.gov/benefits", requiredDocuments = listOf("Proof of Pregnancy", "Government ID", "Income Declaration")),
            GovernmentScheme("gov_2", "Postpartum Lactation & Infant Care Subsidy", "State Family Care Bureau", "Covers double electric breast pump equipment and 6 lactation consultant sessions.", "All mothers within 6 months postpartum.", financialAssistanceAmount = 600.0, applicationStatus = SchemeApplicationStatus.ELIGIBLE, officialPortalUrl = "https://statefamilycare.gov/lactation", requiredDocuments = listOf("Birth Certificate / Hospital Delivery Note"))
        )
    )
    override val governmentSchemes: StateFlow<List<GovernmentScheme>> = _governmentSchemes.asStateFlow()

    private val _expenseRecords = MutableStateFlow(
        listOf(
            ExpenseRecord("exp_1", "2026-03-20", "28-Week Ultrasound Co-pay", ExpenseCategory.PRENATAL_VISIT, amount = 45.0, paymentMethod = "HSA Card", claimsReimbursed = true),
            ExpenseRecord("exp_2", "2026-03-15", "Prenatal Iron & Calcium Supplements", ExpenseCategory.MEDICINE, amount = 32.50, paymentMethod = "Credit Card", claimsReimbursed = false),
            ExpenseRecord("exp_3", "2026-03-10", "Ergonomic Maternity Support Pillow", ExpenseCategory.BABY_GEAR, amount = 68.0, paymentMethod = "Debit Card", claimsReimbursed = false)
        )
    )
    override val expenseRecords: StateFlow<List<ExpenseRecord>> = _expenseRecords.asStateFlow()

    override fun updateMaternalProfile(profile: MaternalProfile) {
        _maternalProfile.value = profile
    }

    override fun updateBabyProfile(profile: BabyProfile) {
        _babyProfile.value = profile
    }

    override fun updateDigitalTwin(twin: MotherBabyDigitalTwin) {
        _digitalTwin.value = twin
    }

    override fun refreshVitals() {
        val current = _vitals.value
        val newHeartRate = (70..82).random()
        val newFetalHeartRate = (138..148).random()
        val newSystolic = (114..122).random()
        val newDiastolic = (74..82).random()

        _vitals.value = current.copy(
            heartRateBpm = newHeartRate,
            fetalHeartRateBpm = newFetalHeartRate,
            bloodPressureSystolic = newSystolic,
            bloodPressureDiastolic = newDiastolic,
            lastUpdatedTime = "Just now"
        )
    }

    override fun triggerSos() {
        _sosState.value = SosState(
            isSosActive = true,
            triggerTime = "Just now",
            latitude = 37.7749,
            longitude = -122.4194,
            currentAddress = "742 Evergreen Terrace, San Francisco, CA",
            statusText = "EMERGENCY ALERT ACTIVATED - Dispatching medical assistance & notifying primary contacts",
            dispatchStage = SosDispatchStage.NOTIFYING_CONTACTS
        )
    }

    override fun cancelSos() {
        _sosState.value = SosState(
            isSosActive = false,
            triggerTime = null,
            statusText = "Monitoring normal",
            dispatchStage = SosDispatchStage.IDLE
        )
    }

    override fun addEmergencyContact(contact: EmergencyContact) {
        _emergencyContacts.update { list -> list + contact }
    }

    override fun deleteEmergencyContact(contactId: String) {
        _emergencyContacts.update { list -> list.filter { it.id != contactId } }
    }

    override fun addMedicalReport(report: MedicalScanReport) {
        _medicalReports.update { list -> listOf(report) + list }
    }

    override fun bookAppointment(
        doctorId: String,
        date: String,
        slot: String,
        type: AppointmentType
    ): Appointment {
        val doc = _doctors.value.find { it.id == doctorId }
        val newAppointment = Appointment(
            id = "app_${UUID.randomUUID().toString().take(6)}",
            doctorId = doctorId,
            doctorName = doc?.name ?: "Doctor",
            specialty = doc?.specialty ?: "Specialist",
            appointmentDate = date,
            appointmentTimeSlot = slot,
            type = type,
            status = AppointmentStatus.UPCOMING,
            meetingLink = if (type == AppointmentType.VIDEO_CALL) "https://umbilica.care/telehealth/v-${(1000..9999).random()}" else null,
            notes = "Scheduled appointment via Umbilica app."
        )
        _appointments.update { list -> listOf(newAppointment) + list }
        return newAppointment
    }

    override fun cancelAppointment(appointmentId: String) {
        _appointments.update { list ->
            list.map { app ->
                if (app.id == appointmentId) app.copy(status = AppointmentStatus.CANCELLED) else app
            }
        }
    }

    override fun logMood(moodLog: MoodLog) {
        _moodLogs.update { list -> listOf(moodLog) + list }
    }

    override fun toggleRoutineCompletion(routineId: String) {
        _wellnessRoutines.update { list ->
            list.map { routine ->
                if (routine.id == routineId) routine.copy(isCompletedToday = !routine.isCompletedToday)
                else routine
            }
        }
    }

    override fun toggleMilestoneAchieved(milestoneId: String) {
        _babyMilestones.update { list ->
            list.map { milestone ->
                if (milestone.id == milestoneId) {
                    val nextAchieved = !milestone.isAchieved
                    milestone.copy(
                        isAchieved = nextAchieved,
                        achievementDate = if (nextAchieved) "Today" else null
                    )
                } else milestone
            }
        }
    }

    // Healthcare Tools Modification Implementations
    override fun logKick(kickLog: KickLog) {
        _kickLogs.update { list -> listOf(kickLog) + list }
    }

    override fun logKick(count: Int, durationSeconds: Int, notes: String) {
        val newKickLog = KickLog(
            id = "k_${UUID.randomUUID().toString().take(6)}",
            timestamp = "Just now",
            kickCount = count,
            durationSeconds = durationSeconds,
            notes = notes
        )
        _kickLogs.update { list -> listOf(newKickLog) + list }
    }

    override fun addContraction(contractionLog: ContractionLog) {
        _contractionLogs.update { list -> listOf(contractionLog) + list }
    }

    override fun addBumpie(bumpie: BumpieEntry) {
        _bumpieEntries.update { list -> listOf(bumpie) + list }
    }

    override fun toggleIsItSafeFavorite(entryId: String) {
        _isItSafeEntries.update { list ->
            list.map { entry ->
                if (entry.id == entryId) entry.copy(isFavorite = !entry.isFavorite) else entry
            }
        }
    }

    override fun addSymptomLog(symptomLog: SymptomLog) {
        _symptomLogs.update { list -> listOf(symptomLog) + list }
    }

    override fun updateBirthPreferences(preferences: BirthPreferences) {
        _birthPreferences.value = preferences
    }

    override fun addBreastfeedingLog(log: BreastfeedingLog) {
        _breastfeedingLogs.update { list -> listOf(log) + list }
    }

    override fun addPostpartumRecoveryLog(log: PostpartumRecoveryLog) {
        _postpartumRecoveryLogs.update { list -> listOf(log) + list }
    }

    override fun resolveCareGap(careGapId: String) {
        _careGaps.update { list ->
            list.map { careGap ->
                if (careGap.id == careGapId) careGap.copy(isResolved = true, resolutionDate = "Today") else careGap
            }
        }
    }

    override fun addMedicalDocument(document: DocumentVaultItem) {
        _documentVaultItems.update { list -> listOf(document) + list }
    }

    override fun addExpenseRecord(expense: ExpenseRecord) {
        _expenseRecords.update { list -> listOf(expense) + list }
    }

    override fun updateGovernmentSchemeStatus(
        schemeId: String,
        status: SchemeApplicationStatus
    ) {
        _governmentSchemes.update { list ->
            list.map { scheme ->
                if (scheme.id == schemeId) scheme.copy(applicationStatus = status) else scheme
            }
        }
    }

    private val _dashboardStories = MutableStateFlow(
        listOf(
            DashboardStory(
                id = "story_1",
                categoryBadge = "JUST WONDERING...",
                title = "When can I find out my baby's sex?",
                readTimeMinutes = 3,
                summary = "Most parents find out between weeks 18 and 22 during an ultrasound scan, or as early as week 10 via NIPT testing.",
                fullContent = "Around 18 to 22 weeks, an ultrasound scan can visually detect your baby's sex with high accuracy. Non-Invasive Prenatal Testing (NIPT) blood tests can also reveal fetal sex as early as week 10 with over 99% accuracy."
            ),
            DashboardStory(
                id = "story_2",
                categoryBadge = "HEALTH & REMEDIES",
                title = "6 remedies for morning sickness",
                readTimeMinutes = 4,
                summary = "Ginger tea, small frequent meals, hydration, and vitamin B6 can help soothe pregnancy nausea.",
                fullContent = "1. Ginger: Sip ginger tea or ginger ale.\n2. Small Meals: Eat small meals every 2 hours to avoid an empty stomach.\n3. Vitamin B6: Consult your doctor about B6 supplements.\n4. Hydration: Sip cold water or electrolyte drinks.\n5. Bland Foods: Try crackers or toast before rising from bed.\n6. Acupressure: Sea-Bands on wrist pressure points."
            ),
            DashboardStory(
                id = "story_3",
                categoryBadge = "NUTRITION GUIDE",
                title = "Cravings guide",
                readTimeMinutes = 5,
                summary = "Understanding pregnancy cravings, healthy swaps, and when your body needs key nutrients.",
                fullContent = "Pregnancy cravings are normal and often linked to rapid hormonal changes. Satisfy sweet cravings with fresh fruit and dark chocolate, and salt cravings with roasted nuts or seaweed snacks. Always maintain balanced hydration and protein intake!"
            )
        )
    )
    override val dashboardStories: StateFlow<List<DashboardStory>> = _dashboardStories.asStateFlow()

    private val _calendarEvents = MutableStateFlow(
        listOf(
            CalendarEvent(
                id = "cal_1",
                date = "2025-02-20",
                weekNumber = 12,
                title = "12 weeks: You may hear your baby's heartbeat with a Doppler at your next checkup.",
                description = "Your baby's heart rate is around 160 bpm now. Hearing it for the first time is a milestone moment!",
                type = CalendarEventType.MILESTONE,
                categoryBadge = "12 weeks",
                timestamp = "09:00 AM"
            ),
            CalendarEvent(
                id = "cal_2",
                date = "2025-02-20",
                weekNumber = 12,
                title = "12-week bumpie: Celebrate every moment! Document your journey with weekly bumpie photos.",
                description = "Snap a photo of your bump to track your progress week by week.",
                type = CalendarEventType.BUMPIE,
                categoryBadge = "12-week bumpie",
                timestamp = "11:30 AM"
            )
        )
    )
    override val calendarEvents: StateFlow<List<CalendarEvent>> = _calendarEvents.asStateFlow()

    override fun addCalendarEvent(event: CalendarEvent) {
        _calendarEvents.update { list -> listOf(event) + list }
    }

    override fun adjustGestationalDays(deltaDays: Int) {
        _maternalProfile.update { current ->
            var totalDays = current.gestationalAgeWeeks * 7 + current.gestationalAgeDays + deltaDays
            if (totalDays < 7) totalDays = 7
            if (totalDays > 294) totalDays = 294
            val newWeeks = totalDays / 7
            val newDays = totalDays % 7
            val remainingDays = (280 - totalDays).coerceAtLeast(0)

            val updatedProfile = current.copy(
                gestationalAgeWeeks = newWeeks,
                gestationalAgeDays = newDays
            )

            _babyProfile.update { baby ->
                baby.copy(currentGestationalWeek = newWeeks)
            }

            _digitalTwin.update { twin ->
                twin.copy(
                    gestationalWeek = newWeeks,
                    daysToGo = remainingDays
                )
            }

            updatedProfile
        }
    }
}
