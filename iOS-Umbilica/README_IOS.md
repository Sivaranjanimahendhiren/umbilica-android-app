# UMBILICA iOS (Swift / SwiftUI Counterpart)

Welcome to the official iOS SwiftUI counterpart for **UMBILICA**, the advanced AI-powered maternal and fetal health digital twin application.

## Project Structure (`iOS-Umbilica/`)

- `UmbilicaApp.swift`: App entry point with SwiftUI `TabView` navigation (Dashboard, Calendar, Tools, Discover).
- `Theme/ColorExtensions.swift`: Premium color palette including Premium White, Dark Pink (`#D81B60`), Light Pink (`#F8BBD0`), and Deep Berry (`#880E4F`).
- `Models/UmbilicaModels.swift`: Swift structs for Mother & Baby Digital Twins, Smartwatch Vitals, Healthcare Tools (Kick logs, Contraction logs, IsItSafe items, Bumpie entries), AI Medical Scan Reports, Emergency SOS profile, Doctor Connect, and Mental Wellness.
- `ViewModels/UmbilicaViewModel.swift`: Central `ObservableObject` managing app state, telemetry, and live interactive logging.
- `Views/DashboardView.swift`: Gestational timeline header ("12 weeks & 2 days"), 3D baby visual card ("See Sophia up close"), countdown stats, and daily stories carousel.
- `Views/CalendarView.swift`: Monthly calendar view, trimester indicator, and floating action log menu (Note, Symptoms, Bumpie).
- `Views/ToolsGridView.swift`: Grid of all 12+ healthcare tools.
- `Views/Tools/`:
  - `KickTrackerView.swift`: Tap counter, session timer, history.
  - `ContractionTimerView.swift`: Start/Stop contraction timer, intensity selector.
  - `IsItSafeView.swift`: Searchable food/medication safety database with badges (SAFE, CAUTION, AVOID).
  - `SmartwatchVitalsView.swift`: Maternal HR, Fetal HR, SpO2, HRV, and sleep telemetry.
  - `EmergencySosView.swift`: One-touch SOS button, GPS broadcast, and hospital bed dispatch.
  - `AiAnalyservieW.swift`: Medical report OCR & CNN ultrasound scan anomaly detection.
  - `BumpieJournalView.swift`: Bumpie & weight logging.
  - `SymptomLoggerView.swift`: Daily health symptom tracking.
  - `DoctorConnectView.swift`: Teleconsult and appointments.
  - `DocumentVaultView.swift`: Secure medical reports vault.
  - `HospitalFinderView.swift`: LDRP bed and NICU finder.
  - `MentalWellnessView.swift`: Breathing and meditation.

---

## How to Open and Run in Xcode on macOS

1. **Transfer or Clone Repo**: Transfer the project folder to a macOS development machine with Xcode installed (Xcode 15+ recommended).
2. **Create Xcode Project**:
   - Open Xcode and select **Create a new Xcode project**.
   - Choose **iOS** -> **App**.
   - Name the product `Umbilica`, choose **SwiftUI** for Interface, and **Swift** for Language.
   - Save the project in a temporary location or create an Xcode project wrapper around the `iOS-Umbilica` source files.
3. **Add Source Files**:
   - Drag and drop the files from `iOS-Umbilica/` into your Xcode project navigator.
   - Ensure `UmbilicaApp.swift` is recognized as the app entry point (`@main`).
4. **Build and Run**:
   - Select an iPhone simulator (e.g., iPhone 15 Pro).
   - Press **Cmd + R** to build and run the UMBILICA iOS app!
