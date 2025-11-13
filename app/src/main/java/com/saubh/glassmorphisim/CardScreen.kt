package com.saubh.glassmorphisim

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.saubh.glassmorphisim.utils.GlassCard
import com.saubh.glassmorphisim.utils.GradientCirclesBackground

@Composable
fun CardScreen(){
    Box(modifier = Modifier.fillMaxSize().safeContentPadding()) {
        GradientCirclesBackground()
        GlassCard(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(
                "This is a glass card",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White
            )
        }

    }
}