package com.itsmebiwash.aurawidgets.widgets.calendar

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
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itsmebiwash.aurawidgets.base.BaseWidgetProvider
import com.itsmebiwash.aurawidgets.base.BaseWidgetReceiver

class AgendaWidgetReceiver : BaseWidgetReceiver<AgendaWidget>() {
    override val widget = AgendaWidget()
}

/**
 * Sleek, glassmorphic agenda view for upcoming events.
 */
class AgendaWidget : BaseWidgetProvider() {

    @Composable
    override fun WidgetContent() {
        Column(
            modifier = GlanceModifier.fillMaxSize().padding(8.dp)
        ) {
            Text(
                "UPCOMING",
                style = TextStyle(
                    color = ColorProvider(Color.White.copy(alpha = 0.6f)),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(GlanceModifier.height(12.dp))
            
            // Mock Event 1
            EventItem(time = "10:00 AM", title = "Design Sync")
            Spacer(GlanceModifier.height(16.dp))
            // Mock Event 2
            EventItem(time = "02:30 PM", title = "Weekly Review")
        }
    }

    @Composable
    private fun EventItem(time: String, title: String) {
        Row(
            modifier = GlanceModifier.fillMaxWidth(),
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            // Elegant timeline indicator
            Column(
                modifier = GlanceModifier.width(2.dp).height(24.dp).background(ColorProvider(Color(0xFFD0BCFF))),
                content = {}
            )
            Spacer(GlanceModifier.width(12.dp))
            Column {
                Text(
                    text = title,
                    style = TextStyle(
                        color = ColorProvider(Color.White),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
                Spacer(GlanceModifier.height(2.dp))
                Text(
                    text = time,
                    style = TextStyle(
                        color = ColorProvider(Color.White.copy(alpha = 0.7f)),
                        fontSize = 12.sp
                    )
                )
            }
        }
    }
}
