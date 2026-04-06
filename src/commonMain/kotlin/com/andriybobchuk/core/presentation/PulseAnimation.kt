package com.andriybobchuk.core.presentation

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable

/**
 * Returns a pulsing alpha value (0.3f..1f) for use in active tracking indicators.
 */
@Composable
fun rememberPulseAlpha(durationMs: Int = 1000): Float {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    return infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMs),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    ).value
}
