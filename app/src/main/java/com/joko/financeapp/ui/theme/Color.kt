package com.joko.financeapp.ui.theme

import androidx.compose.ui.graphics.Color

// Premium Brand Colors (Ocean Teal & Emerald)
val PrimaryTeal = Color(0xFF00796B)
val PrimaryTealDark = Color(0xFF004D40)
val PrimaryTealLight = Color(0xFF4DB6AC)

val OceanBlue = Color(0xFF0277BD)
val OceanBlueDark = Color(0xFF004C8C)
val OceanBlueLight = Color(0xFF58A5F0)

// Semantic Colors
val SuccessGreen = Color(0xFF10B981)   // Vibrant Emerald for Income
val DangerRed = Color(0xFFEF4444)      // Clean Ruby for Expense
val WarningYellow = Color(0xFFF59E0B)  // Aesthetic amber

// Neutral Colors
val BackgroundLight = Color(0xFFF8FAFC) // Slate 50 for premium light bg
val SurfaceLight = Color(0xFFFFFFFF)
val BackgroundDark = Color(0xFF0F172A)  // Very dark slate for dark mode
val SurfaceDark = Color(0xFF1E293B)     // Slate 800

val TextPrimaryLight = Color(0xFF1E293B)
val TextPrimaryDark = Color(0xFFF8FAFC)

val OutlineLight = Color(0xFFE2E8F0)
val OutlineDark = Color(0xFF334155)

// Gradients & Accents
val GradientStart = Color(0xFF0EA5E9)   // Ocean Blue
val GradientEnd = Color(0xFF10B981)     // Emerald
val GradientIncomeStart = Color(0xFF10B981)
val GradientIncomeEnd = Color(0xFF059669)
val GradientExpenseStart = Color(0xFFEF4444)
val GradientExpenseEnd = Color(0xFFDC2626)

// Category Chart Colors (vibrant, distinct palette)
val CategoryColors = listOf(
    Color(0xFF6366F1), // Indigo
    Color(0xFF8B5CF6), // Violet
    Color(0xFFEC4899), // Pink
    Color(0xFFF97316), // Orange
    Color(0xFF14B8A6), // Teal
    Color(0xFF0EA5E9), // Sky Blue
    Color(0xFFF59E0B), // Amber
    Color(0xFF84CC16), // Lime
    Color(0xFF06B6D4), // Cyan
    Color(0xFFEF4444), // Red
    Color(0xFF10B981), // Emerald
    Color(0xFFE879F9), // Fuchsia
)

fun getCategoryColor(index: Int): Color {
    return CategoryColors[index % CategoryColors.size]
}