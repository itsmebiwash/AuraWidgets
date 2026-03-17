package com.itsmebiwash.aurawidgets.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itsmebiwash.aurawidgets.ui.theme.AuraWidgetsTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AuraWidgetsTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("AuraWidgets", fontWeight = FontWeight.Bold) },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.background,
                                titleContentColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                ) { padding ->
                    WidgetDashboard(modifier = Modifier.padding(padding))
                }
            }
        }
    }
}

@Composable
fun WidgetDashboard(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Available Widgets",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Long press on your home screen to add these premium widgets.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
        }
        
        // Items representing widgets (visual preview would be here)
        items(5) { index ->
            WidgetPreviewCard(index = index)
        }
    }
}

@Composable
fun WidgetPreviewCard(index: Int) {
    val titles = listOf(
        "Minimalist Digital Clock",
        "Hyper-Local Weather",
        "System Monitor (RAM/Battery)",
        "Sleek Agenda",
        "Step Counter Ring"
    )
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = MaterialTheme.shapes.large
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titles[index], style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(24.dp))
            // Placeholder for Widget Graphic
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
            )
        }
    }
}
