package com.itsmebiwash.aurawidgets.widgets.time

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.glance.GlanceModifier
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itsmebiwash.aurawidgets.base.BaseWidgetProvider
import com.itsmebiwash.aurawidgets.base.BaseWidgetReceiver

class MinimalClockWidgetReceiver : BaseWidgetReceiver<MinimalClockWidget>() {
    override val widget = MinimalClockWidget()
}

/**
 * A perfectly clean minimalist digital clock.
 */
class MinimalClockWidget : BaseWidgetProvider() {

    @Composable
    override fun WidgetContent() {
        // High-end minimalist design
        Box(
            modifier = GlanceModifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.Horizontal.CenterHorizontally) {
                Text(
                    text = "10:24",
                    style = TextStyle(
                        color = ColorProvider(Color.White),
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(GlanceModifier.height(4.dp))
                Text(
                    text = "OCTOBER 14",
                    style = TextStyle(
                        color = ColorProvider(Color.White.copy(alpha = 0.7f)),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
            }
        }
    }
}
