package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.R

// Custom Geist Pixel font families for the retro-pixel look
val GeistPixelGridFontFamily = FontFamily(
    Font(R.font.geist_pixel_variable, FontWeight.Normal)
)

val GeistPixelSquareFontFamily = FontFamily(
    Font(R.font.geist_pixel_variable, FontWeight.Normal)
)

// Official Geist Pixel Variable Font from Geist_Pixel.zip
val GeistPixelFontFamily = FontFamily(
    Font(R.font.geist_pixel_variable, FontWeight.Normal)
)

// Standard Clean Sans-Serif font family for ultimate legibility of descriptions, buttons, and menus
val StandardFontFamily = FontFamily.SansSerif

// Centralized default typography configuration
private val defaultTypography = Typography()

// Set of Material typography styles globally using the Geist Pixel font family and enforcing bold weights
val Typography = Typography(
    displayLarge = defaultTypography.displayLarge.copy(fontFamily = GeistPixelFontFamily),
    displayMedium = defaultTypography.displayMedium.copy(fontFamily = GeistPixelFontFamily),
    displaySmall = defaultTypography.displaySmall.copy(fontFamily = GeistPixelFontFamily),
    headlineLarge = defaultTypography.headlineLarge.copy(fontFamily = GeistPixelFontFamily),
    headlineMedium = defaultTypography.headlineMedium.copy(fontFamily = GeistPixelFontFamily),
    headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = GeistPixelFontFamily),
    titleLarge = defaultTypography.titleLarge.copy(fontFamily = GeistPixelFontFamily),
    titleMedium = defaultTypography.titleMedium.copy(fontFamily = GeistPixelFontFamily),
    titleSmall = defaultTypography.titleSmall.copy(fontFamily = GeistPixelFontFamily),
    bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = StandardFontFamily, fontWeight = FontWeight.Normal),
    bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = StandardFontFamily, fontWeight = FontWeight.Normal),
    bodySmall = defaultTypography.bodySmall.copy(fontFamily = StandardFontFamily, fontWeight = FontWeight.Normal),
    labelLarge = defaultTypography.labelLarge.copy(fontFamily = StandardFontFamily, fontWeight = FontWeight.Bold),
    labelMedium = defaultTypography.labelMedium.copy(fontFamily = StandardFontFamily, fontWeight = FontWeight.Bold),
    labelSmall = defaultTypography.labelSmall.copy(fontFamily = StandardFontFamily, fontWeight = FontWeight.Bold)
)

