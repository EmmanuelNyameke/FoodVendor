package com.app.foodvendor.core.ui.theme // Defines the theme package.

// Imports Compose dark-theme detection.
import androidx.compose.foundation.isSystemInDarkTheme

// Imports Material 3.
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

// Imports Composable.
import androidx.compose.runtime.Composable

// Imports Compose Color.
import androidx.compose.ui.graphics.Color


// ---------------------------------------------------------
// DARK THEME COLORS
// ---------------------------------------------------------

// Dark background color.
// This MUST be declared before DarkColorScheme.
private val ColorDarkBackground =
    Color(0xFF071A0D)

// Dark surface color.
// This MUST be declared before DarkColorScheme.
private val ColorDarkSurface =
    Color(0xFF0D2414)


// ---------------------------------------------------------
// LIGHT COLOR SCHEME
// ---------------------------------------------------------

// Defines the light color scheme.
private val LightColorScheme = lightColorScheme(

    // Main application color.
    primary = FoodGreen,

    // Secondary application color.
    secondary = FoodDarkGreen,

    // Tertiary application color.
    tertiary = FoodGreen,

    // Main background.
    background = FoodWhite,

    // Surface background.
    surface = FoodWhite,

    surfaceVariant = FoodLightGreen,

    // Text placed on primary.
    onPrimary = FoodWhite,

    // Text placed on secondary.
    onSecondary = FoodWhite,

    // Text placed on tertiary.
    onTertiary = FoodWhite,

    // Main background text.
    onBackground = FoodBlack,

    // Surface text.
    onSurface = FoodBlack,

    onSurfaceVariant = FoodDarkGreen,

    // Error color.
    error = FoodError
)


// ---------------------------------------------------------
// DARK COLOR SCHEME
// ---------------------------------------------------------

// Defines the dark color scheme.
private val DarkColorScheme = darkColorScheme(

    // Main dark-theme green.
    primary = FoodGreenLight,

    // Secondary green.
    secondary = FoodLightGreen,

    // Tertiary green.
    tertiary = FoodGreen,

    // Dark background.
    background = ColorDarkBackground,

    // Dark surface.
    surface = ColorDarkSurface,

    surfaceVariant = Color(0xFF163A22),

    // Text on green.
    onPrimary = FoodWhite,

    // Text on secondary.
    onSecondary = FoodBlack,

    // Text on tertiary.
    onTertiary = FoodWhite,

    // Background text.
    onBackground = FoodWhite,

    // Surface text.
    onSurface = FoodWhite,

    onSurfaceVariant = FoodLightGreen,

    // Error color.
    error = FoodError
)


// ---------------------------------------------------------
// APPLICATION THEME
// ---------------------------------------------------------

// Applies the application theme.
@Composable
fun FoodVendorTheme(

    // Uses the device dark mode by default.
    darkTheme: Boolean = isSystemInDarkTheme(),

    // We intentionally disable dynamic colors.
    dynamicColor: Boolean = false,

    // Contains the application's UI.
    content: @Composable () -> Unit
) {

    // Chooses our own color scheme.
    val colorScheme =
        if (darkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        }

    // Applies Material 3.
    MaterialTheme(

        // Applies our color scheme.
        colorScheme = colorScheme,

        // Applies our typography.
        typography = Typography,

        // Displays application content.
        content = content
    )
}