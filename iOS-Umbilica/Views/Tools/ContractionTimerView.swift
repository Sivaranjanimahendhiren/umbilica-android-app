import SwiftUI

struct ContractionTimerView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    let intensities = ["Mild", "Moderate", "Strong", "Severe"]

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            VStack(spacing: 24) {
                VStack(spacing: 6) {
                    Text("LABOR CONTRACTION TIMER")
                        .font(.system(size: 11, weight: .bold))
                        .tracking(1.2)
                        .foregroundColor(.deepBerry)

                    Text(viewModel.isContractionActive ? "Contraction in Progress..." : "Tap to Start Contraction")
                        .font(.system(size: 22, weight: .bold))
                        .foregroundColor(.textPrimary)
                }
                .padding(.top, 10)

                // Intensity Selector
                ScrollView(.horizontal, showsIndicators: false) {
                    HStack(spacing: 10) {
                        ForEach(intensities, id: \.self) { intensity in
                            Button(action: { viewModel.selectedContractionIntensity = intensity }) {
                                Text(intensity)
                                    .font(.system(size: 14, weight: .semibold))
                                    .padding(.horizontal, 16)
                                    .padding(.vertical, 8)
                                    .background(viewModel.selectedContractionIntensity == intensity ? Color.deepBerry : Color.white)
                                    .foregroundColor(viewModel.selectedContractionIntensity == intensity ? .white : .textPrimary)
                                    .cornerRadius(20)
                            }
                        }
                    }
                    .padding(.horizontal, 16)
                }

                // Big Action Button
                Button(action: { viewModel.toggleContraction() }) {
                    ZStack {
                        Circle()
                            .fill(viewModel.isContractionActive ? Color.red : Color.deepBerry)
                            .frame(width: 220, height: 220)
                            .shadow(color: (viewModel.isContractionActive ? Color.red : Color.deepBerry).opacity(0.4), radius: 16, x: 0, y: 8)

                        VStack(spacing: 8) {
                            Image(systemName: viewModel.isContractionActive ? "stop.fill" : "play.fill")
                                .font(.system(size: 40))
                                .foregroundColor(.white)

                            Text(viewModel.isContractionActive ? "STOP" : "START")
                                .font(.system(size: 28, weight: .heavy))
                                .foregroundColor(.white)
                        }
                    }
                }
                .padding(.vertical, 10)

                // Contraction Logs History
                VStack(alignment: .leading, spacing: 12) {
                    Text("Contraction History")
                        .font(.system(size: 16, weight: .bold))
                        .foregroundColor(.textPrimary)

                    ScrollView {
                        VStack(spacing: 10) {
                            ForEach(viewModel.contractionLogs) { log in
                                HStack {
                                    VStack(alignment: .leading, spacing: 4) {
                                        Text("Duration: \(log.durationSeconds)s • Intensity: \(log.intensity)")
                                            .font(.system(size: 15, weight: .bold))
                                            .foregroundColor(.textPrimary)
                                        Text("Interval: \(log.intervalSeconds / 60) mins apart")
                                            .font(.system(size: 13, weight: .medium))
                                            .foregroundColor(.textSecondary)
                                    }
                                    Spacer()
                                    Text(log.startTime, style: .time)
                                        .font(.system(size: 12, weight: .medium))
                                        .foregroundColor(.deepBerry)
                                }
                                .padding(14)
                                .background(Color.white)
                                .cornerRadius(14)
                            }
                        }
                    }
                }
                .padding(.horizontal, 16)
            }
        }
        .navigationTitle("Contraction Timer")
        .navigationBarTitleDisplayMode(.inline)
    }
}
