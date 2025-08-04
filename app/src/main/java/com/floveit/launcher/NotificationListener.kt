package com.floveit.launcher

import android.app.Notification
import android.content.Context
import android.content.Intent
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val notification = sbn.notification
        val extras = notification.extras

        val title = extras.getString(Notification.EXTRA_TITLE)
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()
        val packageName = sbn.packageName

        // Send this to your custom launcher or store in shared state
        CustomNotificationManager.addNotification(
            CustomNotification(title, text, packageName)
        )

        // Cancel original notification (optional)
        cancelNotification(sbn.key)
    }
}

data class CustomNotification(
    val title: String?,
    val text: String?,
    val packageName: String
)

object CustomNotificationManager {
    private val _notifications = MutableStateFlow<List<CustomNotification>>(emptyList())
    val notifications = _notifications.asStateFlow()

    fun addNotification(notification: CustomNotification) {
        _notifications.update { listOf(notification) + it }
    }
}

fun Context.requestNotificationAccess() {
    startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"))
}