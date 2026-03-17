package com.itsmebiwash.aurawidgets

import android.app.Application
import androidx.work.Configuration

class AuraWidgetsApp : Application(), Configuration.Provider {
    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setMinimumLoggingLevel(android.util.Log.INFO)
            .build()
            
    override fun onCreate() {
        super.onCreate()
        // Initialize any global components here if needed
    }
}
