import SwiftUI

struct KickTrackerView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var kickNotes = ""
    @State private var showingFinishAlert = false

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            VStack(spacing: 24) {
                // Header Info
                VStack(spacing: 6) {
                    Text("FETAL KICK COUNTER")
                        .font(.system(size: 11, weight: .bold))
                        .tracking(1.2)
                        .foregroundColor(.darkPink)

                    Text(viewModel.isTrackingKicks ? "Session in Progress" : "Tap when baby kicks")
                        .font(.system(size: 22, weight: .bold))
                        .foregroundColor(.textPrimary)
                }
                .padding(.top, 10)

                // Big Counter Tap Area
                ZStack {
                    Circle()
                        .fill(
                            LinearGradient(
                                colors: viewModel.isTrackingKicks ? [Color.darkPink, Color.deepBerry] : [Color.gray.opacity(0.2), Color.gray.opacity(0.3)],
                                startPoint: .topLeading,
                                endPoint: .bottomTrailing
                            )
                        )
                        .frame(width: 240, height: 240)
                        .shadow(color: viewModel.isTrackingKicks ? Color.darkPink.opacity(0.4) : Color.clear, radius: 16, x: 0, y: 8)

                    VStack(spacing: 8) {
                        Image(systemName: "figure.walk.motion")
                            .font(.system(size: 44))
                            .foregroundColor(.white)

                        Text("\(viewModel.currentKickCount)")
                            .font(.system(size: 64, weight: .heavy))
                            .foregroundColor(.white)

                        Text("Kicks Recorded")
                            .font(.system(size: 14, weight: .semibold))
                            .foregroundColor(.white.opacity(0.8))
                    }
                }
                .onTapGesture {
                    if viewModel.isTrackingKicks {
                        viewModel.recordKick()
                    }
                }
                .disabled(!viewModel.isTrackingKicks)

                // Controls
                HStack(spacing: 16) {
                    if !viewModel.isTrackingKicks {
                        Button(action: { viewModel.startKickSession() }) {
                            Text("Start Kick Session")
                                .font(.system(size: 16, weight: .bold))
                                .foregroundColor(.white)
                                .frame(maxWidth: .infinity)
                                .padding()
                                .background(Color.darkPink)
                                .cornerRadius(16)
                        }
                    } else {
                        Button(action: { showingFinishAlert = true }) {
                            Text("Finish Session")
                                .font(.system(size: 16, weight: .bold))
                                .foregroundColor(.white)
                                .frame(maxWidth: .infinity)
                                .padding()
                                .background(Color.deepBerry)
                                .cornerRadius(16)
                        }
                    }
                }
                .padding(.horizontal, 24)

                // History List
                VStack(alignment: .leading, spacing: 12) {
                    Text("Recent Kick Sessions")
                        .font(.system(size: 16, weight: .bold))
                        .foregroundColor(.textPrimary)

                    ScrollView {
                        VStack(spacing: 10) {
                            ForEach(viewModel.kickLogs) { log in
                                HStack {
                                    VStack(alignment: .leading, spacing: 4) {
                                        Text("\(log.kickCount) Kicks in \(log.durationSeconds / 60) mins")
                                            .font(.system(size: 15, weight: .bold))
                                            .foregroundColor(.textPrimary)
                                        Text(log.notes)
                                            .font(.system(size: 13, weight: .medium))
                                            .foregroundColor(.textSecondary)
                                    }
                                    Spacer()
                                    Text(log.date, style: .date)
                                        .font(.system(size: 12, weight: .medium))
                                        .foregroundColor(.darkPink)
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
            .padding(.vertical, 16)
        }
        .navigationTitle("Kick Tracker")
        .navigationBarTitleDisplayMode(.inline)
        .alert("Finish Kick Session", isPresented: $showingFinishAlert) {
            TextField("Add notes (e.g. active after meal)", text: $kickNotes)
            Button("Save") {
                viewModel.finishKickSession(notes: kickNotes)
                kickNotes = ""
            }
            Button("Cancel", role: .cancel) {}
        } message: {
            Text("Great job tracking! Save this session to your log.")
        }
    }
}
