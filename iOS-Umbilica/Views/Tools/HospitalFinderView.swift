import SwiftUI

struct HospitalFinderView: View {
    @ObservedObject var viewModel: UmbilicaViewModel

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 16) {
                    ForEach(viewModel.nearbyHospitals) { hospital in
                        VStack(alignment: .leading, spacing: 10) {
                            HStack {
                                Text(hospital.hospitalName)
                                    .font(.system(size: 16, weight: .bold))
                                    .foregroundColor(.textPrimary)
                                Spacer()
                                Text("\(hospital.distanceKm) km")
                                    .font(.system(size: 13, weight: .bold))
                                    .foregroundColor(.pink)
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
        .navigationTitle("Hospital Finder")
        .navigationBarTitleDisplayMode(.inline)
    }
}
