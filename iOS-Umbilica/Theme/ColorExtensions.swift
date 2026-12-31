import SwiftUI

extension Color {
    // Brand Colors for Umbilica iOS
    static let premiumWhite = Color(hex: "FAFAFA")
    static let cardBackground = Color(hex: "FFFFFF")
    static let darkPink = Color(hex: "D81B60")
    static let lightPink = Color(hex: "F8BBD0")
    static let lightPinkBlush = Color(hex: "FCE4EC")
    static let deepBerry = Color(hex: "880E4F")
    static let softPink = Color(hex: "F48FB1")
    static let accentRose = Color(hex: "C2185B")

    // Semantic Colors
    static let umbilicaBackground = Color(hex: "FFF0F5") // Lavender blush / soft pink background
    static let umbilicaSurface = Color(hex: "FFFFFF")
    static let textPrimary = Color(hex: "2D1524")
    static let textSecondary = Color(hex: "6B4E5D")

    // Safety Badges
    static let safetySafe = Color(hex: "2E7D32")
    static let safetyCaution = Color(hex: "ED6C02")
    static let safetyAvoid = Color(hex: "C62828")

    init(hex: String) {
        let scanner = Scanner(string: hex)
        _ = scanner.scanString("#")
        var rgbValue: UInt64 = 0
        scanner.scanHexInt64(&rgbValue)

        let red = Double((rgbValue & 0xFF0000) >> 16) / 255.0
        let green = Double((rgbValue & 0x00FF00) >> 8) / 255.0
        let blue = Double(rgbValue & 0x0000FF) / 255.0

        self.init(red: red, green: green, blue: blue)
    }
}
