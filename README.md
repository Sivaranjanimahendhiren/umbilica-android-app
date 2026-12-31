# UMBILICA 🤱✨
### Integrated Maternal, Pregnancy, Postnatal, and Newborn Healthcare Ecosystem

Umbilica is an enterprise-grade, compassionate, and comprehensive mobile healthcare platform built for Android. It bridges the entire continuum of maternal care—from preconception and pregnancy through postpartum recovery and newborn milestone tracking—combining advanced AI-driven medical analysis, real-time vital monitoring, digital twins, and a supportive community ecosystem.

---

## 🎨 Visual Design & Theme System

Umbilica follows the **Material 3 (M3)** design specification with an expressive, warm, and comforting clinical palette designed specifically for maternal and newborn wellness:

* **Primary Dark Pink (`#D81B60`):** Expressive core brand identity representing warmth, vitality, and care.
* **Secondary Deep Berry (`#880E4F`):** Rich accent color for high-contrast emphasis, headers, and critical call-to-actions.
* **Surface Light Pink (`#F8BBD0`):** Soft, soothing container tones for cards, badges, and interactive feedback.
* **Neutral Premium White & Cream:** Clean medical backdrop ensuring supreme legibility and visual calmness.
* **Dynamic Color Support:** Fully supports Android 12+ Monet dynamic color extraction, falling back gracefully to our custom palette on older versions.

---

## 🚀 Core Features (All 24 Ecosystem Modules)

Umbilica packs 24 specialized modules into an intuitive, responsive architecture:

1. **Mother & Baby Digital Twins:** Interactive visual representations of fetal growth stages and maternal physiological adaptations week-by-week.
2. **Smartwatch Vitals Integration:** Real-time synchronization of heart rate, blood oxygen (SpO2), sleep quality, skin temperature, and stress levels.
3. **AI Medical Report & Scan Analyser:** OCR and computer vision pipelines that instantly decode ultrasound reports, blood work, and prescription notes into plain, actionable insights.
4. **Predictive Abnormality Detection:** Early-warning triage algorithms screening for gestational hypertension, pre-eclampsia risk, and fetal distress indicators.
5. **Telehealth & Doctor Connect:** Direct messaging, virtual video consultations, and appointment management with certified obstetricians and pediatricians.
6. **Emergency SOS & Quick Dispatch:** One-tap crisis activation transmitting live GPS coordinates, medical history, and emergency contacts to local responders and family.
7. **Perinatal Mental Wellness:** Daily mood journaling, guided mindfulness audios, perinatal depression (PPD) risk screening, and CBT exercises.
8. **Maternal & Parenting Community:** Moderated peer support groups, expert Q&A forums, and topic-based community circles.
9. **Breastfeeding & Pumping Tracker:** Dual-side nursing timer, pumping session logs, milk output visualization, and feeding schedule reminders.
10. **Newborn Growth & Development Tracker:** WHO growth standard curves (weight, length, head circumference percentiles) and developmental milestone checklists.
11. **Postpartum Recovery Companion:** Physical and emotional recovery tracking, lochia monitoring, pelvic floor exercise guides, and C-section/episiotomy care logs.
12. **Care Gaps & Clinical Reminders:** Personalized prenatal care schedules, mandatory lab test alerts, and vaccination roadmaps.
13. **Family Ecosystem & Partner Sync:** Multi-user household accounts enabling partners and family members to share kicks, appointment schedules, and updates.
14. **Secure Medical Document Vault:** End-to-end encrypted cloud and local storage for sonograms, lab reports, vaccination cards, and birth certificates.
15. **Trimester-Wise Nutrition & Meal Planner:** Customized dietary plans, safe vs. unsafe food lookup, hydration tracking, and prenatal vitamin logs.
16. **Cost Calculator & Government Schemes:** Pregnancy expense forecasting, medical insurance tracker, and eligible government maternal benefit scheme navigator.
17. **Hospital & Maternity Network Finder:** Geo-located directory of NICU-equipped hospitals, birthing centers, and obstetrician ratings.
18. **Contraction & Kick Timer:** High-precision 5-1-1 contraction rule tracker and interactive fetal kick counter with historical trend charts.
19. **"Is It Safe?" Quick Checker:** Instant safety lookup for medications, foods, herbal teas, skincare ingredients, and activities during pregnancy and lactation.
20. **Bumpie & Milestone Journal:** Visual photo timeline comparing belly growth across weeks with journaling notes and memory scrapbooking.
21. **Symptom Checker & Triage:** Categorized daily symptom logger with severity scoring, red-flag alerts, and immediate home-care vs. clinical advice.
22. **Dynamic Material 3 Theming:** Deep Berry (`#880E4F`), Dark Pink (`#D81B60`), and Light Pink (`#F8BBD0`) adaptive theme system.
23. **Full Accessibility & Inclusive UI:** High contrast mode, dynamic font scaling, 48dp minimum touch targets, and comprehensive TalkBack semantics.
24. **Zero-Knowledge Security & Privacy:** Strict data minimization, local encryption, and HIPAA-aligned privacy controls.

---

## 🛠️ Architecture & Tech Stack

* **Language:** **Kotlin** (100% Kotlin codebase with coroutines and Flow).
* **UI Framework:** **Jetpack Compose** with Material 3 Expressive components.
* **Navigation:** **Jetpack Navigation 3** (`androidx.navigation3`) with type-safe `@Serializable` NavKeys.
* **State Management:** Unidirectional Data Flow (UDF) using **StateFlow**, **SharedFlow**, and lifecycle-aware **ViewModel**.
* **Concurrency:** **Kotlin Coroutines** for asynchronous task execution and reactive stream processing.
* **Adaptive Design:** Multi-pane layouts and responsive grids supporting phones, foldables, and tablets.

---

## 💻 How to Open, Build, and Run

### 1. Prerequisites
* **Android Studio** (Koala, Ladybug, or Jellyfish / newer recommended).
* **JDK 17** or higher configured in Android Studio.
* Android SDK Platform 34 / 35 with build tools.

### 2. Opening the Project in Android Studio
1. Launch Android Studio.
2. Select **Open** (or *File > Open*).
3. Navigate to and select the root directory: `C:/Users/mksiv/AndroidStudioProjects/Umbilica`.
4. Wait for Gradle sync to complete successfully.

### 3. Starting an Android Emulator
1. Open the **Device Manager** in Android Studio (top right toolbar or *Tools > Device Manager*).
2. Create or start an Android Virtual Device (AVD) running **API 34** or **API 35** (e.g., Pixel 7 or Pixel 8 Pro).

### 4. Building from Terminal (Gradle CLI)
Open a terminal in the root project directory (`C:/Users/mksiv/AndroidStudioProjects/Umbilica`) and run the following commands:

* **Build Debug APK:**
  ```bash
  ./gradlew :app:assembleDebug
  ```

* **Install Debug APK on Connected Device / Emulator:**
  ```bash
  ./gradlew :app:installDebug
  ```

* **Launch the App via ADB:**
  ```bash
  adb shell am start -n com.example.umbilica/.MainActivity
  ```

---

## 📄 License & Compliance

Umbilica is built with a commitment to highest medical software standards, patient privacy, and empathetic UX design.
