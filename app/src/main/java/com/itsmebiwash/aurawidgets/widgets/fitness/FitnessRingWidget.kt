package com.itsmebiwash.aurawidgets.widgets.fitness

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.glance.GlanceModifier
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.size
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itsmebiwash.aurawidgets.base.BaseWidgetProvider
import com.itsmebiwash.aurawidgets.base.BaseWidgetReceiver

class FitnessRingWidgetReceiver : BaseWidgetReceiver<FitnessRingWidget>() {
    override val widget = FitnessRingWidget()
}

/**
 * Visual step counter using rings (mocked with text for Glance limitations,
 * could use custom Canvas drawing mapped to bitmaps in a real scenario).
 */
class FitnessRingWidget : BaseWidgetProvider() {

    @Composable
    override fun WidgetContent() {
        Box(
            modifier = GlanceModifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.Horizontal.CenterHorizontally) {
                // In full implementation, this would be an Image displaying a generated circular progress bitmap.
                Text(
                    text = "8,432",
                    style = TextStyle(
                        color = ColorProvider(Color(0xFFEFB8C8)), // Using tertiary theme color
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(GlanceModifier.height(4.dp))
                Text(
                    text = "STEPS TODAY",
                    style = TextStyle(
                        color = ColorProvider(Color.White.copy(alpha = 0.7f)),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        }
    }
}
