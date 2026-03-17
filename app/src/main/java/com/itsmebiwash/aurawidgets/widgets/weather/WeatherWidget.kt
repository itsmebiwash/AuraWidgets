package com.itsmebiwash.aurawidgets.widgets.weather

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.glance.GlanceModifier
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itsmebiwash.aurawidgets.base.BaseWidgetProvider
import com.itsmebiwash.aurawidgets.base.BaseWidgetReceiver

class WeatherWidgetReceiver : BaseWidgetReceiver<WeatherWidget>() {
    override val widget = WeatherWidget()
}

/**
 * Hyper-local weather with forecast metrics.
 */
class WeatherWidget : BaseWidgetProvider() {

    @Composable
    override fun WidgetContent() {
        Column(
            modifier = GlanceModifier.fillMaxSize(),
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                // Placeholder for weather icon (e.g., animated sunny icon later)
                Text(text = "☀️", style = TextStyle(fontSize = 32.sp))
                Spacer(GlanceModifier.width(16.dp))
                Column {
                    Text(
                        text = "NEW YORK",
                        style = TextStyle(
                            color = ColorProvider(Color.White.copy(alpha = 0.8f)),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text(
                        text = "24°",
                        style = TextStyle(
                            color = ColorProvider(Color.White),
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
            Spacer(GlanceModifier.height(8.dp))
            // Forecast summary snippet
            Text(
                "Partly cloudy right now. Highs of 26° later today.",
                style = TextStyle(
                    color = ColorProvider(Color.White.copy(alpha = 0.6f)),
                    fontSize = 12.sp
                )
            )
        }
    }
}
