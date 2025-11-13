package com.saubh.glassmorphisim.utils

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(size = 20.dp),
    onClick: (() -> Unit)? = null,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    backdrop: Backdrop = rememberLayerBackdrop {
        drawRect(Color.Black)
        drawContent()
    },
    content: @Composable ColumnScope.() -> Unit
) {
    val cardModifier = modifier
        .drawBackdrop(
            backdrop = backdrop,
            shape = { shape },
            effects = {
                vibrancy()
                blur(4.dp.toPx())
                lens(24.dp.toPx(), 48.dp.toPx(), true)
            },
            onDrawSurface = {
                drawRect(Color.White.copy(alpha = 0.2f)) // frosty look
            }
        )

    if (onClick != null) {
        Surface(
            modifier = cardModifier,
            shape = shape,
            onClick = onClick,
            enabled = enabled,
            color = Color.Transparent,
            content = {
                Column(
                    modifier = Modifier.padding(contentPadding),
                    content = content
                )
            }
        )
    } else {
        Surface(
            modifier = cardModifier,
            shape = shape,
            color = Color.Transparent,
            content = {
                Column(
                    modifier = Modifier.padding(contentPadding),
                    content = content
                )
            }
        )
    }
}

@Composable
fun GlassSampleCard(
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit = {}
) {
    GlassCard(
        modifier = modifier
            .height(220.dp)
            .fillMaxWidth(.8f),
        shape = RoundedCornerShape(16.dp),
        backdrop = backdrop
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            content()
        }
    }
}

@Composable
fun SwipeableCard(
    order: Int,
    totalCount: Int,
    backdrop: Backdrop,
    onMoveToBack: () -> Unit
) {
    val animatedScale by animateFloatAsState(
        targetValue = 1f - (totalCount - order) * 0.05f,
    )
    val animatedYOffset by animateDpAsState(
        targetValue = ((totalCount - order) * -12).dp,
    )

    Box(
        modifier = Modifier
            .offset { IntOffset(x = 0, y = animatedYOffset.roundToPx()) }
            .graphicsLayer {
                scaleX = animatedScale
                scaleY = animatedScale
            }
            .swipeToBack { onMoveToBack() }
    ) {
        GlassSampleCard(backdrop = backdrop) {
            // Content inside card (optional)
            Box(
                Modifier
                    .size(40.dp)
                    .background(Color.White.copy(alpha = 0.4f), CircleShape)
            )
        }
    }
}


