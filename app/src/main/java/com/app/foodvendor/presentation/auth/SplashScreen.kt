package com.app.foodvendor.presentation.auth

// Imports compose layout
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Restaurant

// Imports Material components
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

// Imports compose
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment

// Imports Modifier
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.foodvendor.core.ui.theme.FoodDarkGreen
import com.app.foodvendor.core.ui.theme.FoodGreen
import com.app.foodvendor.core.ui.theme.FoodLightGreen
import com.app.foodvendor.core.ui.theme.FoodVendorTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

// Displays the initial loading screen
@Composable
fun SplashScreen() {
    val colorScheme = MaterialTheme.colorScheme
    val isDark = colorScheme.background.luminance() < 0.5f

    // Animation states
    val logoScale = remember { Animatable(0.6f) }
    val logoAlpha = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val textOffset = remember { Animatable(30f) }
    val taglineAlpha = remember { Animatable(0f) }

    // Pulsing dot animation driver
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")

    // Trigger animations on first composition
    LaunchedEffect(Unit) {
        launch { logoScale.animateTo(1f, spring(dampingRatio = 0.55f, stiffness = 260f)) }
        launch { logoAlpha.animateTo(1f, tween(500)) }
        delay(250.milliseconds)
        launch { textAlpha.animateTo(1f, tween(600)) }
        launch { textOffset.animateTo(0f, tween(600, easing = FastOutSlowInEasing)) }
        delay(250.milliseconds)
        taglineAlpha.animateTo(1f, tween(700))
    }

    // Background gradient = light screen -> white in light mode but dark green -> very dark green in dark mode
    val backgroundBrush = if (isDark) {
        Brush.verticalGradient(
            colors = listOf(FoodDarkGreen.copy(alpha = 0.35f), colorScheme.background)
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(FoodLightGreen, colorScheme.background)
        )
    }

    // Logo badge gradient
    val badgeBrush = Brush.linearGradient(
        colors = listOf(FoodGreen, FoodDarkGreen)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(brush = backgroundBrush),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo badge
            Box(
                modifier = Modifier
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(brush = badgeBrush),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Restaurant,
                    contentDescription = "App Logo",
                    tint = colorScheme.onPrimary,
                    modifier = Modifier.size(64.dp)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // App Name
            Text(
                text = "Food Vendor",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = FoodGreen,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .alpha(textAlpha.value)
                    .offset(y = textOffset.value.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Tagline
            Text(
                text = "Delicious food, delivered fresh",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colorScheme.onBackground.copy(alpha = 0.65f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(taglineAlpha.value)
            )

            Spacer(modifier = Modifier.height(56.dp))

            // Branded loading indicator
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.alpha(taglineAlpha.value)
            ) {
                repeat(3) { index ->
                    val dotAlpha by infiniteTransition.animateFloat(
                        initialValue = 0.25f,
                        targetValue = 1f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(
                                durationMillis = 700,
                                delayMillis = index * 100,
                                easing = FastOutSlowInEasing
                            ),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "dot$index"
                    )

                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .alpha(dotAlpha)
                            .background(FoodGreen)
                    )
                }
            }
        }

        // Footer branding
        Text(
            text = "v1.0.0",
            fontSize = 11.sp,
            color = colorScheme.onBackground.copy(alpha = 0.4f),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
                .alpha(taglineAlpha.value)
        )
    }
}

// Small helper for luminance without pulling in android.graphics
private fun Color.luminance(): Float = 0.299f * red + 0.587f * green + 0.114f * blue

@Preview(showBackground = true, showSystemUi = true, name = "Splash - Light")
@Composable
private fun SplashLightPreview() {
    FoodVendorTheme(darkTheme = false) { SplashScreen() }
}

@Preview(showBackground = true, showSystemUi = true, name = "Splash - Dark")
@Composable
private fun SplashDarkPreview() {
    FoodVendorTheme(darkTheme = true) { SplashScreen() }
}