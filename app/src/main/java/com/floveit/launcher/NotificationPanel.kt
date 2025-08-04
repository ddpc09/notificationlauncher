package com.floveit.launcher

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp



@Composable
fun NotificationPanel() {
    val notifications by CustomNotificationManager.notifications.collectAsState()
    Column {
        notifications.forEach { notification: CustomNotification ->
            NotificationCard(notification = notification)
        }
    }
}

@Composable
fun NotificationDrawer(onDismiss: () -> Unit) {
    val notifications by CustomNotificationManager.notifications.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onDismiss() } // Tap outside to dismiss
    ) {
        Text("Notifications", fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
        notifications.forEach { notification ->
            NotificationCard(notification = notification)
        }
    }
}

@Composable
fun NotificationCard(notification: CustomNotification) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .padding(8.dp)
            .clickable {
                // Open app manually from package
                val launchIntent = context.packageManager.getLaunchIntentForPackage(notification.packageName)
                launchIntent?.let {
                    context.startActivity(it)
                }
            }
    ) {
        Column(Modifier.padding(8.dp)) {
            Text(notification.title ?: "No Title", fontWeight = FontWeight.Bold)
            Text(notification.text ?: "No Content")
        }
    }
}