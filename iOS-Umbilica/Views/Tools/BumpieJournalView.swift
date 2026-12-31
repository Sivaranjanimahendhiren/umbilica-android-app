import SwiftUI

struct BumpieJournalView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var weightInput = ""
    @State private var noteInput = ""

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 16) {
                    VStack(alignment: .leading, spacing: 12) {
                        Text("Add New Bumpie & Weight")
                            .font(.system(size: 18, weight: .bold))
                            .foregroundColor(.textPrimary)

                        TextField("Weight (kg)", text: $weightInput)
                            .keyboardType(.decimalPad)
                            .padding(14)
                            .background(Color.umbilicaBackground)
                            .cornerRadius(12)

                        TextField("Notes / Reflection", text: $noteInput)
                            .padding(14)
                            .background(Color.umbilicaBackground)
                            .cornerRadius(12)

                        Button(action: {
                            if let w = Double(weightInput) {
                                viewModel.addBumpie(weight: w, note: noteInput)
                                weightInput = ""
                                noteInput = ""
                            }
                        }) {
                            Text("Save Bumpie Entry")
                                .font(.system(size: 16, weight: .bold))
                                .foregroundColor(.white)
                                .frame(maxWidth: .infinity)
                                .padding()
                                .background(Color.accentRose)
                                .cornerRadius(14)
                        }
                    }
                    .padding(16)
                    .background(Color.white)
                    .cornerRadius(16)
                    .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)

                    VStack(alignment: .leading, spacing: 12) {
                        Text("Bumpie History")
                            .font(.system(size: 16, weight: .bold))
                            .foregroundColor(.textPrimary)

                        ForEach(viewModel.bumpieEntries) { entry in
                            HStack {
                                VStack(alignment: .leading, spacing: 4) {
                                    Text("Week \(entry.gestationalWeek) • \(entry.weightKg) kg")
                                        .font(.system(size: 15, weight: .bold))
                                        .foregroundColor(.textPrimary)
                                    Text(entry.note)
                                        .font(.system(size: 13, weight: .medium))
                                        .foregroundColor(.textSecondary)
                                }
                                Spacer()
                                Text(entry.date, style: .date)
                                    .font(.system(size: 12, weight: .medium))
                                    .foregroundColor(.accentRose)
                            }
                            .padding(14)
                            .background(Color.white)
                            .cornerRadius(14)
                        }
                    }
                }
                .padding(16)
            }
        }
        .navigationTitle("Bumpie Journal")
        .navigationBarTitleDisplayMode(.inline)
    }
}
