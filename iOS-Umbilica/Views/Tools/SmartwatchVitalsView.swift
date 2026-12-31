import SwiftUI

struct SmartwatchVitalsView: View {
    @ObservedObject var viewModel: UmbilicaViewModel

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 16) {
                    // Header Status Card
                    HStack(spacing: 16) {
                        ZStack {
                            Circle()
                                .fill(Color.blue.opacity(0.15))
                                .frame(width: 50, height: 50)
                            Image(systemName: "watchface.applewatch.case")
                                .foregroundColor(.blue)
                                .font(.system(size: 22))
                        }

                        VStack(alignment: .leading, spacing: 4) {
                            Text("APPLE WATCH / BLUETOOTH SYNCED")
                                .font(.system(size: 10, weight: .bold))
                                .foregroundColor(.blue)
                            Text("Live Telemetry Active")
                                .font(.system(size: 18, weight: .bold))
                                .foregroundColor(.textPrimary)
                            Text("Last updated: Just now")
                                .font(.system(size: 12, weight: .medium))
                                .foregroundColor(.textSecondary)
                        }
                        Spacer()
                    }
                    .padding(16)
                    .background(Color.white)
                    .cornerRadius(16)
                    .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)

                    // Vitals Grid
                    LazyVGrid(columns: [GridItem(.flexible()), GridItem(.flexible())], spacing: 16) {
                        VitalMetricCard(title: "Maternal Heart Rate", value: "\(viewModel.smartwatchVitals.maternalHeartRate) BPM", subtitle: "Resting normal", icon: "heart.fill", color: .red)
                        VitalMetricCard(title: "Fetal Heart Rate", value: "\(viewModel.smartwatchVitals.fetalHeartRate) BPM", subtitle: "Active baseline", icon: "waveform.path.ecg", color: .darkPink)
                        VitalMetricCard(title: "Blood Oxygen (SpO2)", value: "\(viewModel.smartwatchVitals.bloodOxygenSpO2)%", subtitle: "Optimal oxygenation", icon: "lungs.fill", color: .blue)
                        VitalMetricCard(title: "Heart Rate Variability", value: "\(viewModel.smartwatchVitals.heartRateVariabilityHrv} ms", subtitle: "Balanced recovery", icon: "chart.line.uptrend.xyaxis", color: .purple)
                        VitalMetricCard(title: "Sleep Telemetry", value: "\(viewModel.smartwatchVitals.sleepHours) hrs", subtitle: "Deep REM restorative", icon: "moon.stars.fill", color: .indigo)
                        VitalMetricCard(title: "Skin Temperature", value: "\(viewModel.smartwatchVitals.skinTemperatureCelsius) °C", subtitle: "Normal basal range", icon: "thermometer.medium", color: .orange)
                    }
                }
                .padding(16)
            }
        }
        .navigationTitle("Smartwatch Vitals")
        .navigationBarTitleDisplayMode(.inline)
    }
}

struct VitalMetricCard: View {
    let title: String
    let value: String
    let subtitle: String
    let icon: String
    let color: Color

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            HStack {
                Image(systemName: icon)
                    .foregroundColor(color)
                    .font(.system(size: 20, weight: .semibold))
                Spacer()
                Circle()
                    .fill(color.opacity(0.15))
                    .frame(width: 8, height: 8)
            }

            Text(value)
                .font(.system(size: 22, weight: .bold))
                .foregroundColor(.textPrimary)

            VStack(alignment: .leading, spacing: 2) {
                Text(title)
                    .font(.system(size: 13, weight: .semibold))
                    .foregroundColor(.textPrimary)
                Text(subtitle)
                    .font(.system(size: 11, weight: .medium))
                    .foregroundColor(.textSecondary)
            }
        }
        .padding(16)
        .background(Color.white)
        .cornerRadius(16)
        .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
    }
}
