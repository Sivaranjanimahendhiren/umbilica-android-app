import SwiftUI

@main
struct UmbilicaApp: App {
    @StateObject private var viewModel = UmbilicaViewModel()

    var body: some Scene {
        WindowGroup {
            TabView {
                DashboardView(viewModel: viewModel)
                    .tabItem {
                        Label("Dashboard", systemImage: "house.fill")
                    }

                CalendarView(viewModel: viewModel)
                    .tabItem {
                        Label("Calendar", systemImage: "calendar")
                    }

                ToolsGridView(viewModel: viewModel)
                    .tabItem {
                        Label("Tools", systemImage: "square.grid.2x2.fill")
                    }

                DiscoverView(viewModel: viewModel)
                    .tabItem {
                        Label("Discover", systemImage: "safari.fill")
                    }
            }
            .accentColor(.darkPink)
        }
    }
}

// Discover / Community placeholder view matching Android Discover tab
struct DiscoverView: View {
    @ObservedObject var viewModel: UmbilicaViewModel

    var body: some View {
        NavigationView {
            ZStack {
                Color.umbilicaBackground.ignoresSafeArea()

                ScrollView {
                    VStack(alignment: .leading, spacing: 16) {
                        Text("Discover & Community")
                            .font(.system(size: 24, weight: .bold))
                            .foregroundColor(.textPrimary)

                        Text("Connect with mothers due in October 2026, join expert Q&A sessions, and explore evidence-based prenatal articles.")
                            .font(.system(size: 15, weight: .medium))
                            .foregroundColor(.textSecondary)

                        ForEach(viewModel.dashboardStories) { story in
                            VStack(alignment: .leading, spacing: 8) {
                                Text(story.category.uppercased())
                                    .font(.system(size: 10, weight: .bold))
                                    .foregroundColor(.darkPink)
                                Text(story.title)
                                    .font(.system(size: 17, weight: .bold))
                                    .foregroundColor(.textPrimary)
                                Text(story.content)
                                    .font(.system(size: 14))
                                    .foregroundColor(.textSecondary)
                                    .lineLimit(2)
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
            .navigationTitle("Discover")
            .navigationBarTitleDisplayMode(.inline)
        }
    }
}
