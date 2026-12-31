import SwiftUI

struct DoctorConnectView: View {
    @ObservedObject var viewModel: UmbilicaViewModel

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 16) {
                    Text("Upcoming Appointments")
                        .font(.system(size: 18, weight: .bold))
                        .foregroundColor(.textPrimary)
                        .frame(maxWidth: .infinity, alignment: .leading)

                    ForEach(viewModel.appointments) { apt in
                        VStack(alignment: .leading, spacing: 12) {
                            HStack {
                                VStack(alignment: .leading, spacing: 4) {
                                    Text(apt.doctorName)
                                        .font(.system(size: 16, weight: .bold))
                                        .foregroundColor(.textPrimary)
                                    Text(apt.specialization)
                                        .font(.system(size: 13, weight: .medium))
                                        .foregroundColor(.teal)
                                }
                                Spacer()
                                Button(action: {}) {
                                    Label("Teleconsult", systemImage: "video.fill")
                                        .font(.system(size: 12, weight: .bold))
                                        .padding(.horizontal, 12)
                                        .padding(.vertical, 8)
                                        .background(Color.teal)
                                        .foregroundColor(.white)
                                        .cornerRadius(12)
                                }
                            }

                            Divider()

                            Text("Location: \(apt.location)")
                                .font(.system(size: 13, weight: .medium))
                                .foregroundColor(.textSecondary)

                            Text("Notes: \(apt.notes)")
                                .font(.system(size: 13, weight: .regular))
                                .foregroundColor(.textPrimary)
                        }
                        .padding(16)
                        .background(Color.white)
                        .cornerRadius(16)
                        .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
                    }
                }
                .padding(16)
            }
        }
        .navigationTitle("Doctor Connect")
        .navigationBarTitleDisplayMode(.inline)
    }
}
