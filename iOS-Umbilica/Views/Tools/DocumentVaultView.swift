import SwiftUI

struct DocumentVaultView: View {
    @ObservedObject var viewModel: UmbilicaViewModel

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            ScrollView(showsIndicators: false) {
                VStack(spacing: 16) {
                    HStack {
                        Image(systemName: "folder.fill.badge.plus")
                            .font(.system(size: 24))
                            .foregroundColor(.indigo)
                        Text("Secure Medical Document Vault")
                            .font(.system(size: 16, weight: .bold))
                            .foregroundColor(.textPrimary)
                        Spacer()
                    }
                    .padding(16)
                    .background(Color.white)
                    .cornerRadius(16)
                    .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)

                    ForEach(viewModel.aiReports) { report in
                        HStack(spacing: 16) {
                            Image(systemName: "doc.text.fill")
                                .font(.system(size: 24))
                                .foregroundColor(.indigo)

                            VStack(alignment: .leading, spacing: 4) {
                                Text(report.scanType)
                                    .font(.system(size: 15, weight: .bold))
                                    .foregroundColor(.textPrimary)
                                Text(report.summary)
                                    .font(.system(size: 12, weight: .medium))
                                    .foregroundColor(.textSecondary)
                                    .lineLimit(1)
                            }
                            Spacer()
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
        .navigationTitle("Document Vault")
        .navigationBarTitleDisplayMode(.inline)
    }
}
