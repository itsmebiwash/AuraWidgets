package com.itsmebiwash.aurawidgets.base

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Base receiver for AuraWidgets.
 * Extend this to handle standard widget lifecycle broadcasts.
 */
abstract class BaseWidgetReceiver<T : BaseWidgetProvider> : GlanceAppWidgetReceiver() {
    abstract val widget: T
    override val glanceAppWidget: GlanceAppWidget
        get() = widget
}

/**
 * Base provider class for all AuraWidgets.
 * Features:
 * - Common Glassmorphism / Neumorphism styling.
 * - Handles default padding and corner radiuses.
 * - Provides an abstract method to supply widget-specific UI.
 * 
 * To add a new widget:
 * 1. Extend this class and implement `WidgetContent()`.
 * 2. Create a Receiver extending `BaseWidgetReceiver`.
 * 3. Add to AndroidManifest with appropriate metadata xml.
 */
abstract class BaseWidgetProvider : GlanceAppWidget() {
    
    // Core parameters that could be fetched from SharedPreferences for each widget instance
    protected open val widgetBackgroundColor: ColorProvider
        get() = ColorProvider(Color(0x33FFFFFF)) // Subdued transparent base
    protected open val widgetCornerRadius = 24.dp
    protected open val widgetPadding = 12.dp

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            // Apply standard premium styling
            Box(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .cornerRadius(widgetCornerRadius)
                    .background(widgetBackgroundColor)
                    .padding(widgetPadding),
                contentAlignment = Alignment.Center
            ) {
                WidgetContent()
            }
        }
    }

    /**
     * Override this to provide the specific layout for the widget.
     */
    @androidx.compose.runtime.Composable
    abstract fun WidgetContent()
}
