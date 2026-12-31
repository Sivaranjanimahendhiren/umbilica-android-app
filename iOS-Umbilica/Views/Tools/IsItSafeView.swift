import SwiftUI

struct IsItSafeView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var searchText = ""
    @State private var selectedCategory = "All"

    let categories = ["All", "Food", "Medication", "Activity"]

    var filteredItems: [IsItSafeItem] {
        viewModel.safetyItems.filter { item in
            let matchesSearch = searchText.isEmpty || item.title.localizedCaseInsensitiveContains(searchText) || item.explanation.localizedCaseInsensitiveContains(searchText)
            let matchesCategory = selectedCategory == "All" || item.category == selectedCategory
            return matchesSearch && matchesCategory
        }
    }

    var body: some View {
        ZStack {
            Color.umbilicaBackground.ignoresSafeArea()

            VStack(spacing: 16) {
                // Search Bar
                HStack(spacing: 10) {
                    Image(systemName: "magnifyingglass")
                        .foregroundColor(.textSecondary)
                    TextField("Search food, medications, herbs...", text: $searchText)
                        .foregroundColor(.textPrimary)
                }
                .padding(14)
                .background(Color.white)
                .cornerRadius(14)
                .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
                .padding(.horizontal, 16)
                .padding(.top, 10)

                // Category Filter
                ScrollView(.horizontal, showsIndicators: false) {
                    HStack(spacing: 10) {
                        ForEach(categories, id: \.self) { cat in
                            Button(action: { selectedCategory = cat }) {
                                Text(cat)
                                    .font(.system(size: 14, weight: .semibold))
                                    .padding(.horizontal, 16)
                                    .padding(.vertical, 8)
                                    .background(selectedCategory == cat ? Color.darkPink : Color.white)
                                    .foregroundColor(selectedCategory == cat ? .white : .textPrimary)
                                    .cornerRadius(20)
                            }
                        }
                    }
                    .padding(.horizontal, 16)
                }

                // Items List
                ScrollView {
                    LazyVStack(spacing: 12) {
                        ForEach(filteredItems) { item in
                            SafetyItemCard(item: item)
                        }
                    }
                    .padding(.horizontal, 16)
                }
            }
        }
        .navigationTitle("Is It Safe?")
        .navigationBarTitleDisplayMode(.inline)
    }
}

struct SafetyItemCard: View {
    let item: IsItSafeItem

    var statusColor: Color {
        switch item.status {
        case .safe: return .safetySafe
        case .caution: return .safetyCaution
        case .avoid: return .safetyAvoid
        }
    }

    var body: some View {
        VStack(alignment: .leading, spacing: 12) {
            HStack {
                VStack(alignment: .leading, spacing: 4) {
                    Text(item.category.uppercased())
                        .font(.system(size: 10, weight: .bold))
                        .foregroundColor(.textSecondary)
                    Text(item.title)
                        .font(.system(size: 17, weight: .bold))
                        .foregroundColor(.textPrimary)
                }

                Spacer()

                Text(item.status.rawValue)
                    .font(.system(size: 12, weight: .heavy))
                    .padding(.horizontal, 12)
                    .padding(.vertical, 6)
                    .background(statusColor.opacity(0.15))
                    .foregroundColor(statusColor)
                    .cornerRadius(12)
            }

            Text(item.explanation)
                .font(.system(size: 14, weight: .regular))
                .foregroundColor(.textPrimary)

            Text("Recommendation: \(item.recommendation)")
                .font(.system(size: 13, weight: .medium))
                .foregroundColor(.darkPink)
        }
        .padding(16)
        .background(Color.white)
        .cornerRadius(16)
        .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
    }
}
