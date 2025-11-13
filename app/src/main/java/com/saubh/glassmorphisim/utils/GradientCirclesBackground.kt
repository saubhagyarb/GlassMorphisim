package com.saubh.glassmorphisim.utils

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import kotlin.math.min

@Composable
fun GradientCirclesBackground(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val base = min(w, h)

        val radiusTopRight = base * 1.3f
        val radiusBottomLeft = base * 1.2f

        val topRightCenter = Offset(x = w + radiusTopRight * 0.15f, y = -radiusTopRight * 0.15f)
        val bottomLeftCenter = Offset(x = -radiusBottomLeft * 0.15f, y = h + radiusBottomLeft * 0.15f)

        val blue = Color.Blue
        val brushTopRight = Brush.radialGradient(
            colors = listOf(blue, Color.Transparent),
            center = topRightCenter,
            radius = radiusTopRight
        )

        val brushBottomLeft = Brush.radialGradient(
            colors = listOf(blue, Color.Transparent),
            center = bottomLeftCenter,
            radius = radiusBottomLeft
        )

        drawCircle(brush = brushTopRight, radius = radiusTopRight, center = topRightCenter)
        drawCircle(brush = brushBottomLeft, radius = radiusBottomLeft, center = bottomLeftCenter)
    }
}