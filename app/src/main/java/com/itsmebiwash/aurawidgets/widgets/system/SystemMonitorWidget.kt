package com.itsmebiwash.aurawidgets.widgets.system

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
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itsmebiwash.aurawidgets.base.BaseWidgetProvider
import com.itsmebiwash.aurawidgets.base.BaseWidgetReceiver

class SystemMonitorWidgetReceiver : BaseWidgetReceiver<SystemMonitorWidget>() {
    override val widget = SystemMonitorWidget()
}

/**
 * Real-time stats context block for Home Screen.
 */
class SystemMonitorWidget : BaseWidgetProvider() {

    @Composable
    override fun WidgetContent() {
        Row(
            modifier = GlanceModifier.fillMaxSize(),
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            SystemStatItem(title = "BATTERY", value = "84%", modifier = GlanceModifier.defaultWeight())
            SystemStatItem(title = "RAM", value = "1.2GB", modifier = GlanceModifier.defaultWeight())
            SystemStatItem(title = "STORAGE", value = "64GB", modifier = GlanceModifier.defaultWeight())
        }
    }

    @Composable
    private fun SystemStatItem(title: String, value: String, modifier: GlanceModifier) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.Horizontal.CenterHorizontally
        ) {
            Text(
                text = value,
                style = TextStyle(
                    color = ColorProvider(Color.White),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )
            )
            Spacer(GlanceModifier.height(4.dp))
            Text(
                text = title,
                style = TextStyle(
                    color = ColorProvider(Color.White.copy(alpha = 0.5f)),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            )
        }
    }
}
