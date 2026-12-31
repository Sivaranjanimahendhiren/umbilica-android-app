import SwiftUI

struct DashboardView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @State private var showingBabyModal = false
    @State private var selectedStory: DashboardStory? = nil

    var body: some View {
        NavigationView {
            ZStack {
                Color.umbilicaBackground.ignoresSafeArea()

                ScrollView(showsIndicators: false) {
                    VStack(spacing: 20) {
                        // 1. Gestational Timeline Header
                        gestationalHeaderSection

                        // 2. Central Baby Visual Card ("See Sophia up close")
                        centralBabyCardSection

                        // 3. Countdown Stats & Digital Twin Quick Cards
                        statsGridSection

                        // 4. Daily Stories Carousel
                        dailyStoriesSection

                        Spacer(height: 40)
                    }
                    .padding(.horizontal, 16)
                    .padding(.top, 10)
                }
            }
            .navigationTitle("Umbilica")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .navigationBarTrailing) {
                    Button(action: {
                        // Notification action
                    }) {
                        Image(systemName: "bell.badge.fill")
                            .foregroundColor(.darkPink)
                    }
                }
            }
            .sheet(isPresented: $showingBabyModal) {
                BabyDigitalTwinModalView(viewModel: viewModel)
            }
            .sheet(item: $selectedStory) { story in
                StoryDetailModalView(story: story)
            }
        }
    }

    // MARK: - Gestational Header
    private var gestationalHeaderSection: some View {
        HStack {
            Button(action: { viewModel.adjustGestationalDays(-1) }) {
                Image(systemName: "chevron.left")
                    .font(.system(size: 16, weight: .bold))
                    .foregroundColor(.deepBerry)
                    .padding(10)
                    .background(Color.white)
                    .clipShape(Circle())
                    .shadow(color: Color.black.opacity(0.05), radius: 4, x: 0, y: 2)
            }

            Spacer()

            VStack(spacing: 4) {
                Text("GESTATIONAL TIMELINE")
                    .font(.system(size: 11, weight: .semibold))
                    .tracking(1.2)
                    .foregroundColor(.deepBerry.opacity(0.8))

                Text("\(viewModel.maternalProfile.gestationalAgeWeeks) weeks & \(viewModel.maternalProfile.gestationalAgeDays) days")
                    .font(.system(size: 20, weight: .bold))
                    .foregroundColor(.textPrimary)

                Text("Due: \(viewModel.maternalProfile.dueDate)")
                    .font(.system(size: 12, weight: .medium))
                    .foregroundColor(.textSecondary)
            }

            Spacer()

            Button(action: { viewModel.adjustGestationalDays(1) }) {
                Image(systemName: "chevron.right")
                    .font(.system(size: 16, weight: .bold))
                    .foregroundColor(.deepBerry)
                    .padding(10)
                    .background(Color.white)
                    .clipShape(Circle())
                    .shadow(color: Color.black.opacity(0.05), radius: 4, x: 0, y: 2)
            }
        }
        .padding(16)
        .background(
            LinearGradient(
                gradient: Gradient(colors: [Color.lightPinkBlush, Color.white]),
                startPoint: .topLeading,
                endPoint: .bottomTrailing
            )
        )
        .cornerRadius(20)
        .shadow(color: Color.darkPink.opacity(0.1), radius: 8, x: 0, y: 4)
    }

    // MARK: - Central Baby Card
    private var centralBabyCardSection: some View {
        ZStack {
            RoundedRectangle(cornerRadius: 24)
                .fill(
                    LinearGradient(
                        gradient: Gradient(colors: [Color.darkPink, Color.deepBerry]),
                        startPoint: .topLeading,
                        endPoint: .bottomTrailing
                    )
                )
                .shadow(color: Color.darkPink.opacity(0.3), radius: 12, x: 0, y: 6)

            VStack(alignment: .leading, spacing: 16) {
                HStack {
                    VStack(alignment: .leading, spacing: 4) {
                        Text("MEET YOUR BABY")
                            .font(.system(size: 11, weight: .bold))
                            .tracking(1.5)
                            .foregroundColor(.white.opacity(0.8))

                        Text(viewModel.babyProfile.name)
                            .font(.system(size: 28, weight: .heavy))
                            .foregroundColor(.white)
                    }

                    Spacer()

                    ZStack {
                        Circle()
                            .fill(Color.white.opacity(0.2))
                            .frame(width: 50, height: 50)
                        Image(systemName: "heart.fill")
                            .foregroundColor(.white)
                            .font(.system(size: 22))
                    }
                }

                HStack(spacing: 12) {
                    Label(viewModel.babyProfile.fruitComparison, systemImage: "leaf.fill")
                        .font(.system(size: 13, weight: .semibold))
                        .padding(.horizontal, 12)
                        .padding(.vertical, 6)
                        .background(Color.white.opacity(0.2))
                        .cornerRadius(12)
                        .foregroundColor(.white)

                    Label("~ \(viewModel.babyProfile.weightGrams)g", systemImage: "scalemass.fill")
                        .font(.system(size: 13, weight: .semibold))
                        .padding(.horizontal, 12)
                        .padding(.vertical, 6)
                        .background(Color.white.opacity(0.2))
                        .cornerRadius(12)
                        .foregroundColor(.white)
                }

                Text(viewModel.babyProfile.activeMilestone)
                    .font(.system(size: 14, weight: .medium))
                    .foregroundColor(.white.opacity(0.9))

                Button(action: { showingBabyModal = true }) {
                    HStack {
                        Image(systemName: "cube.transparent.fill")
                        Text("See \(viewModel.babyProfile.name) up close (3D Twin)")
                            .font(.system(size: 15, weight: .bold))
                        Spacer()
                        Image(systemName: "arrow.right")
                    }
                    .foregroundColor(.darkPink)
                    .padding()
                    .background(Color.white)
                    .cornerRadius(16)
                }
            }
            .padding(20)
        }
    }

    // MARK: - Stats Grid Section
    private var statsGridSection: some View {
        LazyVGrid(columns: [GridItem(.flexible()), GridItem(.flexible())], spacing: 16) {
            StatCard(title: "Days to Due Date", value: "196 days", subtitle: "Trimester 1", icon: "calendar.badge.clock", color: Color.darkPink)
            StatCard(title: "Fetal Heart Rate", value: "\(viewModel.smartwatchVitals.fetalHeartRate) BPM", subtitle: "Active & Healthy", icon: "waveform.path.ecg", color: Color.deepBerry)
            StatCard(title: "Maternal Weight", value: "\(String(format: "%.1f", viewModel.maternalProfile.currentWeightKg)) kg", subtitle: "+2.7 kg total gain", icon: "figure.stand", color: Color.accentRose)
            StatCard(title: "Sleep Quality", value: "\(viewModel.smartwatchVitals.sleepHours) hrs", subtitle: "Restorative sleep", icon: "moon.stars.fill", color: Color.purple)
        }
    }

    // MARK: - Daily Stories Carousel
    private var dailyStoriesSection: some View {
        VStack(alignment: .leading, spacing: 12) {
            HStack {
                Text("Daily Wisdom & Stories")
                    .font(.system(size: 18, weight: .bold))
                    .foregroundColor(.textPrimary)
                Spacer()
                Text("See All")
                    .font(.system(size: 13, weight: .semibold))
                    .foregroundColor(.darkPink)
            }

            ScrollView(.horizontal, showsIndicators: false) {
                HStack(spacing: 16) {
                    ForEach(viewModel.dashboardStories) { story in
                        StoryCard(story: story) {
                            selectedStory = story
                        }
                    }
                }
            }
        }
    }
}

// MARK: - Supporting Subviews
struct StatCard: View {
    let title: String
    let value: String
    let subtitle: String
    let icon: String
    let color: Color

    var body: some View {
        VStack(alignment: .leading, spacing: 10) {
            HStack {
                Image(systemName: icon)
                    .foregroundColor(color)
                    .font(.system(size: 18, weight: .semibold))
                Spacer()
                Circle()
                    .fill(color.opacity(0.1))
                    .frame(width: 8, height: 8)
            }

            Text(value)
                .font(.system(size: 20, weight: .bold))
                .foregroundColor(.textPrimary)

            VStack(alignment: .leading, spacing: 2) {
                Text(title)
                    .font(.system(size: 12, weight: .medium))
                    .foregroundColor(.textSecondary)
                Text(subtitle)
                    .font(.system(size: 11, weight: .regular))
                    .foregroundColor(color)
            }
        }
        .padding(16)
        .background(Color.white)
        .cornerRadius(16)
        .shadow(color: Color.black.opacity(0.04), radius: 6, x: 0, y: 2)
    }
}

struct StoryCard: View {
    let story: DashboardStory
    let action: () -> Void

    var body: some View {
        VStack(alignment: .leading, spacing: 10) {
            ZStack(alignment: .bottomLeading) {
                Rectangle()
                    .fill(LinearGradient(colors: [Color.lightPink, Color.darkPink.opacity(0.6)], startPoint: .top, endPoint: .bottom))
                    .frame(width: 220, height: 120)
                    .cornerRadius(12)

                Image(systemName: story.imageName)
                    .font(.system(size: 32))
                    .foregroundColor(.white)
                    .padding(12)
            }

            Text(story.category.uppercased())
                .font(.system(size: 10, weight: .bold))
                .foregroundColor(.darkPink)

            Text(story.title)
                .font(.system(size: 15, weight: .bold))
                .foregroundColor(.textPrimary)
                .lineLimit(2)

            Text(story.readTime)
                .font(.system(size: 11, weight: .medium))
                .foregroundColor(.textSecondary)
        }
        .frame(width: 220)
        .padding(12)
        .background(Color.white)
        .cornerRadius(16)
        .shadow(color: Color.black.opacity(0.05), radius: 6, x: 0, y: 3)
        .onTapGesture(perform: action)
    }
}

struct BabyDigitalTwinModalView: View {
    @ObservedObject var viewModel: UmbilicaViewModel
    @Environment(\.presentationMode) var presentationMode

    var body: some View {
        NavigationView {
            VStack(spacing: 24) {
                ZStack {
                    Circle()
                        .fill(Color.lightPinkBlush)
                        .frame(width: 160, height: 160)

                    Image(systemName: "figure.child.and.lock.fill")
                        .font(.system(size: 64))
                        .foregroundColor(.darkPink)
                }
                .padding(.top, 20)

                VStack(spacing: 8) {
                    Text("Baby \(viewModel.babyProfile.name) Digital Twin")
                        .font(.system(size: 24, weight: .bold))
                        .foregroundColor(.textPrimary)

                    Text("Gestational Week \(viewModel.maternalProfile.gestationalAgeWeeks)")
                        .font(.system(size: 16, weight: .medium))
                        .foregroundColor(.darkPink)
                }

                Form {
                    Section(header: Text("Fetal Biometry & Stats")) {
                        HStack {
                            Text("Estimated Weight")
                            Spacer()
                            Text("\(viewModel.babyProfile.weightGrams) grams").bold()
                        }
                        HStack {
                            Text("Crown-Rump Length")
                            Spacer()
                            Text("\(viewModel.babyProfile.lengthCm) cm").bold()
                        }
                        HStack {
                            Text("Fetal Heartbeat")
                            Spacer()
                            Text("\(viewModel.babyProfile.heartbeatBpm) BPM").bold()
                        }
                        HStack {
                            Text("Size Comparison")
                            Spacer()
                            Text(viewModel.babyProfile.fruitComparison).bold()
                        }
                    }

                    Section(header: Text("Anatomical Milestones")) {
                        Text(viewModel.babyProfile.activeMilestone)
                            .font(.system(size: 14))
                            .foregroundColor(.textSecondary)
                    }
                }
            }
            .navigationTitle("3D Baby Twin")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .navigationBarTrailing) {
                    Button("Done") { presentationMode.wrappedValue.dismiss() }
                        .foregroundColor(.darkPink)
                }
            }
        }
    }
}

struct StoryDetailModalView: View {
    let story: DashboardStory
    @Environment(\.presentationMode) var presentationMode

    var body: some View {
        NavigationView {
            ScrollView {
                VStack(alignment: .leading, spacing: 16) {
                    Text(story.category.uppercased())
                        .font(.system(size: 12, weight: .bold))
                        .foregroundColor(.darkPink)

                    Text(story.title)
                        .font(.system(size: 26, weight: .bold))
                        .foregroundColor(.textPrimary)

                    Text(story.readTime)
                        .font(.system(size: 13, weight: .medium))
                        .foregroundColor(.textSecondary)

                    Divider()

                    Text(story.content)
                        .font(.system(size: 16, weight: .regular))
                        .foregroundColor(.textPrimary)
                        .lineSpacing(6)

                    Spacer()
                }
                .padding(20)
            }
            .navigationTitle("Daily Wisdom")
            .navigationBarTitleDisplayMode(.inline)
            .toolbar {
                ToolbarItem(placement: .navigationBarTrailing) {
                    Button("Close") { presentationMode.wrappedValue.dismiss() }
                        .foregroundColor(.darkPink)
                }
            }
        }
    }
}
