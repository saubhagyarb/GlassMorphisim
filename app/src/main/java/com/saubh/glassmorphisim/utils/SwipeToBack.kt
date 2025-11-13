package com.saubh.glassmorphisim.utils

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.calculateTargetValue
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.splineBasedDecay
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.verticalDrag
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.unit.IntOffset
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.joinAll
import kotlin.math.absoluteValue
import kotlin.math.min
import kotlin.math.roundToInt

fun Modifier.swipeToBack(
    onMoveToBack: () -> Unit
): Modifier = composed {

    val offsetY = remember { Animatable(0f) }
    val rotation = remember { Animatable(0f) }

    var leftSide = true
    var triggered = false

    pointerInput(Unit) {
        val decay = splineBasedDecay<Float>(this)

        coroutineScope {
            while (true) {

                offsetY.stop()
                val velocityTracker = VelocityTracker()

                awaitPointerEventScope {
                    val down = awaitFirstDown().id

                    verticalDrag(down) { change ->
                        val newOffset = offsetY.value + change.positionChange().y
                        val xPos = change.previousPosition.x

                        leftSide = xPos < size.width / 2

                        val ratio = if (leftSide) {
                            xPos / (size.width / 2)
                        } else {
                            (size.width - xPos) / (size.width / 2)
                        }

                        val rot = (1f - ratio) * 4f

                        launch {
                            offsetY.snapTo(newOffset)
                            rotation.snapTo(if (leftSide) rot else -rot)
                        }

                        velocityTracker.addPosition(change.uptimeMillis, change.position)
                        change.consume()
                    }
                }

                val velocity = velocityTracker.calculateVelocity().y
                val predicted = decay.calculateTargetValue(offsetY.value, velocity)

                // Not enough velocity → Snap back
                if (predicted.absoluteValue <= size.height) {
                    launch { offsetY.animateTo(0f) }
                    launch { rotation.animateTo(0f) }
                    continue
                }

                // Enough velocity → Swipe up + boomerang animation
                val duration = 600
                val maxDistance = (size.height * 4).toFloat()
                val flingDistance = min(predicted.absoluteValue + size.height, maxDistance)

                val rotations = min(
                    360f * (predicted.absoluteValue / size.height).roundToInt(),
                    360f * 3 // max 3 spins
                )

                val overshoot = rotations + 12f

                val jobs = listOf(
                    launch {
                        rotation.animateTo(
                            targetValue = if (leftSide) rotations else -rotations,
                            animationSpec = keyframes {
                                durationMillis = duration
                                0f at 0
                                (if (leftSide) overshoot else -overshoot) at duration - 50 with LinearOutSlowInEasing
                                (if (leftSide) rotations else -rotations) at duration
                            }
                        )
                        rotation.snapTo(0f)
                    },
                    launch {
                        offsetY.animateTo(
                            targetValue = 0f,
                            animationSpec = keyframes {
                                durationMillis = duration
                                -flingDistance at duration / 2 with CubicBezierEasing(0.42f, 0f, 0.58f, 1f)
                                40f at duration - 70
                            }
                        ) {
                            if (value <= -size.height * 2 && !triggered) {
                                onMoveToBack()
                                triggered = true
                            }
                        }
                    }
                )

                jobs.joinAll()
                triggered = false
            }
        }
    }
        .offset { IntOffset(0, offsetY.value.roundToInt()) }
        .graphicsLayer {
            transformOrigin = TransformOrigin.Center
            rotationZ = rotation.value
        }
}