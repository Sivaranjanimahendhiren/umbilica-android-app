import SwiftUI

struct SymptomLoggerView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var selectedSymptom = "Nausea"
    @State private var severity = 2.0
    @State private var notes = ""

    let commonSymptoms = ["Nausea", "Fatigue", "Backache", "Headache", "Cramping", "Heartburn"]

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 16) {
                    VStack(alignment: .leading, spacing: 12) {
                        Text("Log Daily Symptom")
                            .font(.system(size: 18, weight: .bold))
                            .foregroundColor(.textPrimary)

                        Picker("Symptom", selection: $selectedSymptom) {
                            ForEach(commonSymptoms, id: \.self) { symptom in
                                Text(symptom).tag(symptom)
                            }
                        }
                        .pickerStyle(.menu)

                        VStack(alignment: .leading, spacing: 6) {
                            Text("Severity: \(Int(severity)) / 5")
                                .font(.system(size: 14, weight: .semibold))
                            Slider(value: $severity, in: 1...5, step: 1)
                                .accentColor(.orange)
                        }

                        TextField("Notes / Observations", text: $notes)
                            .padding(14)
                            .background(Color.umbilicaBackground)
                            .cornerRadius(12)

                        Button(action: {
                            // Save symptom logic
                            notes = ""
                        }) {
                            Text("Save Symptom Log")
                                .font(.system(size: 16, weight: .bold))
                                .foregroundColor(.white)
                                .frame(maxWidth: .infinity)
                                .padding()
                                .background(Color.orange)
                                .cornerRadius(14)
                        }
                    }
                    .padding(16)
                    .background(Color.white)
                    .cornerRadius(16)
                    .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
                }
                .padding(16)
            }
        }
        .navigationTitle("Symptom Logger")
        .navigationBarTitleDisplayMode(.inline)
    }
}
