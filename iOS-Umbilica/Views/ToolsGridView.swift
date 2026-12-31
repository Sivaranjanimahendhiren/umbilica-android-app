import SwiftUI

struct ToolsGridView: View {
    @ObservedObject var viewModel: UmbilicaViewModel

    let columns = [GridItem(.flexible()), GridItem(.flexible())]

    var body: some View {
        NavigationView {
            ZStack {
                Color.umbilicaBackground.ignoresSafeArea()

                ScrollView(showsIndicators: false) {
                    LazyVGrid(columns: columns, spacing: 16) {
                        NavigationLink(destination: KickTrackerView(viewModel: viewModel)) {
                            ToolCard(title: "Kick Tracker", subtitle: "Fetal activity counter", icon: "figure.walk.motion", color: .darkPink)
                        }

                        NavigationLink(destination: ContractionTimerView(viewModel: viewModel)) {
                            ToolCard(title: "Contraction Timer", subtitle: "Labor interval tracker", icon: "timer", color: .deepBerry)
                        }

                        NavigationLink(destination: IsItSafeView(viewModel: viewModel)) {
                            ToolCard(title: "Is It Safe?", subtitle: "Food & med database", icon: "checkmark.shield.fill", color: .green)
                        }

                        NavigationLink(destination: SmartwatchVitalsView(viewModel: viewModel)) {
                            ToolCard(title: "Smartwatch Vitals", subtitle: "HR, SpO2 & telemetry", icon: "watchface.applewatch.case", color: .blue)
                        }

                        NavigationLink(destination: EmergencySosView(viewModel: viewModel)) {
                            ToolCard(title: "Emergency SOS", subtitle: "One-touch emergency dispatch", icon: "sos.circle.fill", color: .red)
                        }

                        NavigationLink(destination: AiAnalyservieW(viewModel: viewModel)) {
                            ToolCard(title: "AI Medical Analyzer", subtitle: "OCR & Ultrasound CNN scan", icon: "sparkles", color: .purple)
                        }

                        NavigationLink(destination: BumpieJournalView(viewModel: viewModel)) {
                            ToolCard(title: "Bumpie Journal", subtitle: "Photo & weight tracker", icon: "camera.fill", color: .accentRose)
                        }

                        NavigationLink(destination: SymptomLoggerView(viewModel: viewModel)) {
                            ToolCard(title: "Symptom Logger", subtitle: "Daily health tracking", icon: "cross.case.fill", color: .orange)
                        }

                        NavigationLink(destination: DoctorConnectView(viewModel: viewModel)) {
                            ToolCard(title: "Doctor Connect", subtitle: "Appointments & teleconsult", icon: "stethoscope", color: .teal)
                        }

                        NavigationLink(destination: DocumentVaultView(viewModel: viewModel)) {
                            ToolCard(title: "Document Vault", subtitle: "Medical reports & lab tests", icon: "folder.fill", color: .indigo)
                        }

                        NavigationLink(destination: HospitalFinderView(viewModel: viewModel)) {
                            ToolCard(title: "Hospital Finder", subtitle: "LDRP beds & NICU level", icon: "cross.fill", color: .pink)
                        }

                        NavigationLink(destination: MentalWellnessView(viewModel: viewModel)) {
                            ToolCard(title: "Mental Wellness", subtitle: "Breathing & meditation", icon: "heart.fill", color: .darkPink)
                        }
                    }
                    .padding(16)
                }
            }
            .navigationTitle("Healthcare Tools")
            .navigationBarTitleDisplayMode(.inline)
        }
    }
}

struct ToolCard: View {
    let title: String
    let subtitle: String
    let icon: String
    let color: Color

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            ZStack {
                Circle()
                    .fill(color.opacity(0.15))
                    .frame(width: 44, height: 44)
                Image(systemName: icon)
                    .foregroundColor(color)
                    .font(.system(size: 20, weight: .semibold))
            }

            VStack(alignment: .leading, spacing: 4) {
                Text(title)
                    .font(.system(size: 16, weight: .bold))
                    .foregroundColor(.textPrimary)
                Text(subtitle)
                    .font(.system(size: 12, weight: .medium))
                    .foregroundColor(.textSecondary)
                    .lineLimit(2)
            }
        }
        .frame(maxWidth: .infinity, alignment: .leading)
        .padding(16)
        .background(Color.white)
        .cornerRadius(18)
        .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
    }
}
