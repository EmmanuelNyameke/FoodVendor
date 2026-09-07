package com.app.foodvendor.core.ui.theme // Defines the theme package.

// Imports Material 3 typography.
import androidx.compose.material3.Typography

// Imports TextStyle.
import androidx.compose.ui.text.TextStyle

// Imports default font family.
import androidx.compose.ui.text.font.FontFamily

// Imports font weights.
import androidx.compose.ui.text.font.FontWeight

// Imports scalable text units.
import androidx.compose.ui.unit.sp

// Defines the application's typography.
val Typography = Typography(

    // Large body text.
    bodyLarge = TextStyle(
        // Uses the system font.
        fontFamily = FontFamily.Default,

        // Uses normal font weight.
        fontWeight = FontWeight.Normal,

        // Sets the text size.
        fontSize = 16.sp,

        // Sets the line height.
        lineHeight = 24.sp,

        // Sets letter spacing.
        letterSpacing = 0.5.sp
    ),

    // Large screen titles.
    headlineLarge = TextStyle(
        // Uses the default font.
        fontFamily = FontFamily.Default,

        // Makes the title bold.
        fontWeight = FontWeight.Bold,

        // Sets the title size.
        fontSize = 32.sp,

        // Sets the line height.
        lineHeight = 40.sp
    ),

    // Medium screen titles.
    headlineMedium = TextStyle(
        // Uses the default font.
        fontFamily = FontFamily.Default,

        // Makes the title bold.
        fontWeight = FontWeight.Bold,

        // Sets the title size.
        fontSize = 24.sp,

        // Sets the line height.
        lineHeight = 32.sp
    ),

    // Section titles.
    titleLarge = TextStyle(
        // Uses the default font.
        fontFamily = FontFamily.Default,

        // Makes the title semi-bold.
        fontWeight = FontWeight.SemiBold,

        // Sets the title size.
        fontSize = 22.sp,

        // Sets the line height.
        lineHeight = 28.sp
    )
)