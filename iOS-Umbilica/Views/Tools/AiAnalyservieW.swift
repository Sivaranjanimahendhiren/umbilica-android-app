import SwiftUI

struct AiAnalyservieW: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var isAnalyzing = false
    @State private var showScanResults = false

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 20) {
                    // Header card
                    VStack(alignment: .leading, spacing: 12) {
                        HStack {
                            ZStack {
                                Circle()
                                    .fill(Color.purple.opacity(0.15))
                                    .frame(width: 50, height: 50)
                                Image(systemName: "sparkles")
                                    .foregroundColor(.purple)
                                    .font(.system(size: 22))
                            }

                            VStack(alignment: .leading, spacing: 4) {
                                Text("AI MEDICAL REPORT & ULTRASOUND OCR")
                                    .font(.system(size: 10, weight: .bold))
                                    .foregroundColor(.purple)
                                Text("CNN Anomaly Detection")
                                    .font(.system(size: 18, weight: .bold))
                                    .foregroundColor(.textPrimary)
                            }
                            Spacer()
                        }

                        Text("Upload or select a medical report or ultrasound scan to instantly parse clinical biometry, nuchal translucency, and anomaly risks using advanced AI.")
                            .font(.system(size: 14, weight: .medium))
                            .foregroundColor(.textSecondary)

                        Button(action: {
                            isAnalyzing = true
                            DispatchQueue.main.asyncAfter(deadline: .now() + 1.5) {
                                isAnalyzing = false
                                showScanResults = true
                            }
                        }) {
                            HStack {
                                if isAnalyzing {
                                    ProgressView()
                                        .progressViewStyle(CircularProgressViewStyle(tint: .white))
                                    Text("Analyzing Scan & OCR...")
                                } else {
                                    Image(systemName: "doc.text.magnifyingglass")
                                    Text("Scan Sample Ultrasound Report")
                                }
                            }
                            .font(.system(size: 16, weight: .bold))
                            .foregroundColor(.white)
                            .frame(maxWidth: .infinity)
                            .padding()
                            .background(Color.purple)
                            .cornerRadius(16)
                        }
                    }
                    .padding(16)
                    .background(Color.white)
                    .cornerRadius(16)
                    .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)

                    // Previous Reports Section
                    VStack(alignment: .leading, spacing: 12) {
                        Text("Analyzed Report History")
                            .font(.system(size: 16, weight: .bold))
                            .foregroundColor(.textPrimary)

                        ForEach(viewModel.aiReports) { report in
                            VStack(alignment: .leading, spacing: 12) {
                                HStack {
                                    Text(report.scanType)
                                        .font(.system(size: 16, weight: .bold))
                                        .foregroundColor(.textPrimary)
                                    Spacer()
                                    Text(report.status)
                                        .font(.system(size: 12, weight: .heavy))
                                        .padding(.horizontal, 10)
                                        .padding(.vertical, 4)
                                        .background(Color.green.opacity(0.15))
                                        .foregroundColor(.green)
                                        .cornerRadius(8)
                                }

                                Text(report.summary)
                                    .font(.system(size: 14, weight: .regular))
                                    .foregroundColor(.textPrimary)

                                VStack(alignment: .leading, spacing: 4) {
                                    Text("Key Findings:")
                                        .font(.system(size: 12, weight: .bold))
                                        .foregroundColor(.textSecondary)

                                    ForEach(report.findings, id: \.self) { finding in
                                        Label(finding, systemImage: "checkmark.circle.fill")
                                            .font(.system(size: 12, weight: .medium))
                                            .foregroundColor(.deepBerry)
                                    }
                                }
                            }
                            .padding(16)
                            .background(Color.white)
                            .cornerRadius(16)
                            .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
                        }
                    }
                }
                .padding(16)
            }
        }
        .navigationTitle("AI Medical Analyzer")
        .navigationBarTitleDisplayMode(.inline)
    }
}
