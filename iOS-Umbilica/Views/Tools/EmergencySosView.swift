import SwiftUI

struct EmergencySosView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var isSosActivated = false
    @State private var broadcastStatus = "Ready to Broadcast SOS"

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 24) {
                    // Big SOS Button Card
                    VStack(spacing: 16) {
                        Text("EMERGENCY MATERNAL SOS")
                            .font(.system(size: 12, weight: .bold))
                            .tracking(1.5)
                            .foregroundColor(.red)

                        Button(action: {
                            isSosActivated.toggle()
                            broadcastStatus = isSosActivated ? "SOS BROADCASTING GPS & VITALS..." : "Ready to Broadcast SOS"
                        }) {
                            ZStack {
                                Circle()
                                    .fill(
                                        LinearGradient(
                                            colors: isSosActivated ? [Color.red, Color.orange] : [Color.red.opacity(0.8), Color.red],
                                            startPoint: .topLeading,
                                            endPoint: .bottomTrailing
                                        )
                                    )
                                    .frame(width: 200, height: 200)
                                    .shadow(color: Color.red.opacity(0.5), radius: 20, x: 0, y: 10)

                                VStack(spacing: 8) {
                                    Image(systemName: "sos.circle.fill")
                                        .font(.system(size: 48))
                                        .foregroundColor(.white)

                                    Text(isSosActivated ? "ACTIVE SOS" : "HOLD FOR SOS")
                                        .font(.system(size: 18, weight: .heavy))
                                        .foregroundColor(.white)
                                }
                            }
                        }

                        Text(broadcastStatus)
                            .font(.system(size: 14, weight: .semibold))
                            .foregroundColor(isSosActivated ? .red : .textSecondary)
                    }
                    .padding(24)
                    .background(Color.white)
                    .cornerRadius(20)
                    .shadow(color: Color.black.opacity(0.05), radius: 8, x: 0, y: 4)

                    // Emergency Contacts
                    VStack(alignment: .leading, spacing: 12) {
                        Text("Emergency Contacts")
                            .font(.system(size: 16, weight: .bold))
                            .foregroundColor(.textPrimary)

                        ForEach(viewModel.emergencyContacts) { contact in
                            HStack {
                                VStack(alignment: .leading, spacing: 4) {
                                    Text(contact.name)
                                        .font(.system(size: 15, weight: .bold))
                                        .foregroundColor(.textPrimary)
                                    Text("\(contact.relation) • \(contact.phoneNumber)")
                                        .font(.system(size: 13, weight: .medium))
                                        .foregroundColor(.textSecondary)
                                }
                                Spacer()
                                Button(action: {
                                    // Call action
                                }) {
                                    Image(systemName: "phone.fill")
                                        .foregroundColor(.white)
                                        .padding(10)
                                        .background(Color.red)
                                        .clipShape(Circle())
                                }
                            }
                            .padding(14)
                            .background(Color.white)
                            .cornerRadius(14)
                        }
                    }

                    // Hospital Bed Dispatch
                    VStack(alignment: .leading, spacing: 12) {
                        Text("Nearby Maternity Hospital Bed Dispatch")
                            .font(.system(size: 16, weight: .bold))
                            .foregroundColor(.textPrimary)

                        ForEach(viewModel.nearbyHospitals) { hospital in
                            VStack(alignment: .leading, spacing: 8) {
                                HStack {
                                    Text(hospital.hospitalName)
                                        .font(.system(size: 16, weight: .bold))
                                        .foregroundColor(.textPrimary)
                                    Spacer()
                                    Text("\(hospital.distanceKm) km")
                                        .font(.system(size: 13, weight: .semibold))
                                        .foregroundColor(.darkPink)
                                }

                                Text(hospital.address)
                                    .font(.system(size: 13, weight: .medium))
                                    .foregroundColor(.textSecondary)

                                HStack {
                                    Label("\(hospital.availableLDRPBeds} LDRP Beds", systemImage: "bed.double.fill")
                                    Spacer()
                                    Label(hospital.neonatalNICULevel, systemImage: "cross.fill")
                                }
                                .font(.system(size: 12, weight: .semibold))
                                .foregroundColor(.deepBerry)
                                .padding(.top, 4)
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
        .navigationTitle("Emergency SOS")
        .navigationBarTitleDisplayMode(.inline)
    }
}
