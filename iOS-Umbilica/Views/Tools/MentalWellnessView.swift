import SwiftUI

struct MentalWellnessView: View {
    @ObservedObject var viewModel: UmbilicaViewModel

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 16) {
                    ForEach(viewModel.wellnessItems) { item in
                        VStack(alignment: .leading, spacing: 12) {
                            HStack {
                                ZStack {
                                    Circle()
                                        .fill(Color.darkPink.opacity(0.15))
                                        .frame(width: 44, height: 44)
                                    Image(systemName: "heart.fill")
                                        .foregroundColor(.darkPink)
                                }

                                VStack(alignment: .leading, spacing: 4) {
                                    Text(item.title)
                                        .font(.system(size: 16, weight: .bold))
                                        .foregroundColor(.textPrimary)
                                    Text("\(item.type) • \(item.durationMinutes) mins")
                                        .font(.system(size: 12, weight: .semibold))
                                        .foregroundColor(.darkPink)
                                }
                                Spacer()
                            }

                            Text(item.description)
                                .font(.system(size: 14, weight: .regular))
                                .foregroundColor(.textSecondary)

                            Button(action: {}) {
                                Text("Start Session")
                                    .font(.system(size: 14, weight: .bold))
                                    .foregroundColor(.white)
                                    .frame(maxWidth: .infinity)
                                    .padding(12)
                                    .background(Color.darkPink)
                                    .cornerRadius(12)
                            }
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
        .navigationTitle("Mental Wellness")
        .navigationBarTitleDisplayMode(.inline)
    }
}
