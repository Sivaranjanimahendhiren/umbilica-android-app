import SwiftUI

struct CalendarView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var selectedDate = Date()
    @State private var showingActionMenu = false
    @State private var showingBumpieModal = false
    @State private var bumpieWeight = "65.2"
    @State private var bumpieNote = ""

    var body: some View {
        NavigationView {
            ZStack(alignment: .bottomTrailing) {
                Color.umbilicaBackground.ignoresSafeArea()

                ScrollView(showsIndicators: false) {
                    VStack(spacing: 20) {
                        // Trimester Indicator Card
                        trimesterIndicatorCard

                        // Monthly Calendar View
                        monthlyCalendarCard

                        // Scheduled Appointments & Logs for selected day
                        scheduledEventsSection

                        Spacer(height: 100)
                    }
                    .padding(16)
                }

                // Floating Action Log Menu Button
                Button(action: { showingActionMenu.toggle() }) {
                    Image(systemName: "plus")
                        .font(.system(size: 24, weight: .bold))
                        .foregroundColor(.white)
                        .frame(width: 64, height: 64)
                        .background(
                            LinearGradient(colors: [Color.darkPink, Color.deepBerry], startPoint: .topLeading, endPoint: .bottomTrailing)
                        )
                        .clipShape(Circle())
                        .shadow(color: Color.darkPink.opacity(0.4), radius: 8, x: 0, y: 4)
                }
                .padding(24)
                .sheet(isPresented: $showingActionMenu) {
                    ActionLogMenuSheet(
                        onAddBumpie: {
                            showingActionMenu = false
                            showingBumpieModal = true
                        },
                        onAddSymptom: {
                            showingActionMenu = false
                            // Handle symptom logging
                        },
                        onAddNote: {
                            showingActionMenu = false
                            // Handle note logging
                        }
                    )
                    .presentationDetents([.medium])
                }
            }
            .navigationTitle("Calendar & Logs")
            .navigationBarTitleDisplayMode(.inline)
            .sheet(isPresented: $showingBumpieModal) {
                NavigationView {
                    Form {
                        Section(header: Text("Log Bumpie & Weight")) {
                            TextField("Current Weight (kg)", text: $bumpieWeight)
                                .keyboardType(.decimalPad)
                            TextField("Notes or Reflections", text: $bumpieNote)
                        }
                    }
                    .navigationTitle("New Bumpie Entry")
                    .navigationBarTitleDisplayMode(.inline)
                    .toolbar {
                        ToolbarItem(placement: .navigationBarTrailing) {
                            Button("Save") {
                                if let weight = Double(bumpieWeight) {
                                    viewModel.addBumpie(weight: weight, note: bumpieNote)
                                }
                                showingBumpieModal = false
                            }
                            .foregroundColor(.darkPink)
                        }
                        ToolbarItem(placement: .navigationBarLeading) {
                            Button("Cancel") { showingBumpieModal = false }
                        }
                    }
                }
            }
        }
    }

    private var trimesterIndicatorCard: some View {
        HStack(spacing: 16) {
            ZStack {
                Circle()
                    .fill(Color.darkPink.opacity(0.15))
                    .frame(width: 50, height: 50)
                Image(systemName: "calendar.badge.exclamationmark")
                    .foregroundColor(.darkPink)
                    .font(.system(size: 22))
            }

            VStack(alignment: .leading, spacing: 4) {
                Text("TRIMESTER 1 (ACTIVE)")
                    .font(.system(size: 11, weight: .bold))
                    .foregroundColor(.darkPink)
                Text("Week \(viewModel.maternalProfile.gestationalAgeWeeks) of 40")
                    .font(.system(size: 18, weight: .bold))
                    .foregroundColor(.textPrimary)
                Text("Next milestone in 2 weeks")
                    .font(.system(size: 12, weight: .medium))
                    .foregroundColor(.textSecondary)
            }

            Spacer()
        }
        .padding(16)
        .background(Color.white)
        .cornerRadius(16)
        .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
    }

    private var monthlyCalendarCard: some View {
        VStack(alignment: .leading, spacing: 12) {
            DatePicker("Calendar", selection: $selectedDate, displayedComponents: [.date])
                .datePickerStyle(.graphical)
                .accentColor(.darkPink)
        }
        .padding(16)
        .background(Color.white)
        .cornerRadius(16)
        .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
    }

    private var scheduledEventsSection: some View {
        VStack(alignment: .leading, spacing: 12) {
            Text("Scheduled Events & Logs")
                .font(.system(size: 18, weight: .bold))
                .foregroundColor(.textPrimary)

            if viewModel.appointments.isEmpty && viewModel.bumpieEntries.isEmpty {
                Text("No entries for this date.")
                    .font(.system(size: 14))
                    .foregroundColor(.textSecondary)
                    .padding()
            } else {
                ForEach(viewModel.appointments) { apt in
                    HStack(spacing: 12) {
                        Image(systemName: "stethoscope")
                            .foregroundColor(.white)
                            .padding(10)
                            .background(Color.darkPink)
                            .clipShape(Circle())

                        VStack(alignment: .leading, spacing: 4) {
                            Text(apt.doctorName)
                                .font(.system(size: 15, weight: .bold))
                                .foregroundColor(.textPrimary)
                            Text(apt.specialization)
                                .font(.system(size: 13, weight: .medium))
                                .foregroundColor(.textSecondary)
                        }
                        Spacer()
                    }
                    .padding(14)
                    .background(Color.white)
                    .cornerRadius(14)
                    .shadow(color: Color.black.opacity(0.03), radius: 4, x: 0, y: 2)
                }

                ForEach(viewModel.bumpieEntries) { bump in
                    HStack(spacing: 12) {
                        Image(systemName: "camera.fill")
                            .foregroundColor(.white)
                            .padding(10)
                            .background(Color.deepBerry)
                            .clipShape(Circle())

                        VStack(alignment: .leading, spacing: 4) {
                            Text("Bumpie • Week \(bump.gestationalWeek) (\(bump.weightKg) kg)")
                                .font(.system(size: 15, weight: .bold))
                                .foregroundColor(.textPrimary)
                            Text(bump.note)
                                .font(.system(size: 13, weight: .medium))
                                .foregroundColor(.textSecondary)
                        }
                        Spacer()
                    }
                    .padding(14)
                    .background(Color.white)
                    .cornerRadius(14)
                    .shadow(color: Color.black.opacity(0.03), radius: 4, x: 0, y: 2)
                }
            }
        }
    }
}

struct ActionLogMenuSheet: View {
    var onAddBumpie: () -> Void
    var onAddSymptom: () -> Void
    var onAddNote: () -> Void

    var body: some View {
        VStack(spacing: 20) {
            Capsule()
                .fill(Color.gray.opacity(0.3))
                .frame(width: 40, height: 4)
                .padding(.top, 8)

            Text("Quick Actions & Logging")
                .font(.system(size: 18, weight: .bold))
                .foregroundColor(.textPrimary)

            VStack(spacing: 12) {
                Button(action: onAddBumpie) {
                    Label("Log Bumpie & Weight", systemImage: "camera.fill")
                        .font(.system(size: 16, weight: .semibold))
                        .foregroundColor(.white)
                        .frame(maxWidth: .infinity)
                        .padding()
                        .background(Color.darkPink)
                        .cornerRadius(14)
                }

                Button(action: onAddSymptom) {
                    Label("Log Daily Symptom", systemImage: "heart.text.square.fill")
                        .font(.system(size: 16, weight: .semibold))
                        .foregroundColor(.darkPink)
                        .frame(maxWidth: .infinity)
                        .padding()
                        .background(Color.lightPinkBlush)
                        .cornerRadius(14)
                }

                Button(action: onAddNote) {
                    Label("Add Journal Note", systemImage: "note.text")
                        .font(.system(size: 16, weight: .semibold))
                        .foregroundColor(.deepBerry)
                        .frame(maxWidth: .infinity)
                        .padding()
                        .background(Color.white)
                        .overlay(RoundedRectangle(cornerRadius: 14).stroke(Color.deepBerry.opacity(0.3), lineWidth: 1))
                        .cornerRadius(14)
                }
            }
            .padding(.horizontal, 20)

            Spacer()
        }
        .background(Color.white)
    }
}
