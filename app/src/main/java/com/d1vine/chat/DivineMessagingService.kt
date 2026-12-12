package com.d1vine.chat

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class DivineMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        val data = message.data
        val title = data["title"] ?: message.notification?.title ?: "Divine Messenger"
        val body = data["body"] ?: message.notification?.body ?: "Новое сообщение"
        val chatId = data["chatId"] ?: ""
        val isGroup = data["isGroup"] ?: "false"
        showNotification(title, body, chatId, isGroup)
    }

    override fun onNewToken(token: String) {
        // Token registration is connected to the signed-in messenger account by the app layer.
        getSharedPreferences("divine_push", MODE_PRIVATE).edit().putString("fcm_token", token).apply()
    }

    private fun showNotification(title: String, body: String, chatId: String, isGroup: String) {
        val channelId = "divine_messages"
        val manager = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Сообщения", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Новые сообщения Divine Messenger"
                enableVibration(true)
            }
            manager.createNotificationChannel(channel)
        }

        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra("chatId", chatId)
            putExtra("isGroup", isGroup)
        }
        val pending = PendingIntent.getActivity(
            this, chatId.hashCode(), intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pending)
            .build()
        manager.notify(if (chatId.isNotBlank()) chatId.hashCode() else System.currentTimeMillis().toInt(), notification)
    }
}
