package com.saubh.glassmorphisim

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.saubh.glassmorphisim.ui.theme.GlassMorphisimTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Box(
                Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ){
                val backGroundColor = Color.White
                val backDrop = rememberLayerBackdrop{
                    drawRect(backGroundColor)
                    drawContent()
                }

                LiquidGlassScreen(Modifier.layerBackdrop(backdrop = backDrop))

                Row(
                    Modifier
                        .safeContentPadding()
                        .height(64f.dp)
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter),
                    horizontalArrangement = Arrangement.spacedBy(8f.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier
                            .drawBackdrop(
                                backdrop = backDrop,
                                shape = { CircleShape },
                                effects = {
                                    vibrancy()
                                    blur(4f.dp.toPx())
                                    lens(16f.dp.toPx(), 32f.dp.toPx())
                                },
                                onDrawSurface = { drawRect(Color.White.copy(alpha = 0.5f)) }
                            )
                            .fillMaxHeight()
                            .weight(1f)
                    )
                    Box(
                        Modifier
                            .drawBackdrop(
                                backdrop = backDrop,
                                shape = { CircleShape },
                                effects = {
                                    vibrancy()
                                    blur(4f.dp.toPx())
                                    lens(16f.dp.toPx(), 32f.dp.toPx())
                                },
                                onDrawSurface = {
                                    val tint = Color(0xFF0088FF)
                                    drawRect(tint, blendMode = BlendMode.Hue)
                                    drawRect(tint.copy(alpha = 0.75f))
                                }
                            )
                            .aspectRatio(1f)
                    )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LiquidGlassScreenPreview() {
    GlassMorphisimTheme {
        LiquidGlassScreen()
    }
}}