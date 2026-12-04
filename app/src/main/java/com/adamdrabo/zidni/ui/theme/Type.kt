package com.adamdrabo.zidni.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.adamdrabo.zidni.R

// Set of Material typography styles to start with
val Manrope = FontFamily(
    Font(R.font.manrope_regular, FontWeight.Normal),
    Font(R.font.manrope_medium, FontWeight.Medium),
    Font(R.font.manrope_semibold, FontWeight.SemiBold),
    Font(R.font.manrope_bold, FontWeight.Bold),
    Font(R.font.manrope_extrabold, FontWeight.ExtraBold),
)

private val Display = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.ExtraBold,
    fontSize = 32.sp,
    lineHeight = 1.2.em,
    letterSpacing = 0.sp,
)

private val Title = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.Bold,
    fontSize = 24.sp,
    lineHeight = 1.25.em,
    letterSpacing = 0.sp,
)

private val Subtitle = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.Bold,
    fontSize = 18.sp,
    lineHeight = 1.3.em,
    letterSpacing = 0.sp,
)

private val Body = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.Normal,
    fontSize = 16.sp,
    lineHeight = 1.5.em,
    letterSpacing = 0.sp,
)

private val BodyStrong = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.SemiBold,
    fontSize = 16.sp,
    lineHeight = 1.5.em,
    letterSpacing = 0.sp,
)

private val ButtonText = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.Bold,
    fontSize = 16.sp,
    lineHeight = 1.2.em,
    letterSpacing = 0.sp,
)

private val Caption = TextStyle(
    fontFamily = Manrope,
    fontWeight = FontWeight.Medium,
    fontSize = 13.sp,
    lineHeight = 1.4.em,
    letterSpacing = 0.sp,
)

private val MaterialDefaults = Typography()

val Typography = Typography(
    displayLarge = MaterialDefaults.displayLarge.copy(fontFamily = Manrope),
    displayMedium = MaterialDefaults.displayMedium.copy(fontFamily = Manrope),
    displaySmall = MaterialDefaults.displaySmall.copy(fontFamily = Manrope),
    headlineLarge = Display,
    headlineMedium = MaterialDefaults.headlineMedium.copy(fontFamily = Manrope),
    headlineSmall = Title,
    titleLarge = Subtitle,
    titleMedium = BodyStrong,
    titleSmall = MaterialDefaults.titleSmall.copy(fontFamily = Manrope),
    bodyLarge = Body,
    bodyMedium = Body,
    bodySmall = Caption,
    labelLarge = ButtonText,
    labelMedium = Caption,
    labelSmall = MaterialDefaults.labelSmall.copy(fontFamily = Manrope),
)