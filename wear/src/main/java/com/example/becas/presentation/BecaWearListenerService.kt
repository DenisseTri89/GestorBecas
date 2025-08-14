package com.example.becas.presentation

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.becas.presentation.utils.Constants
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService

class BecaWearListenerService : WearableListenerService() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onMessageReceived(messageEvent: MessageEvent) {
        if (messageEvent.path == Constants.MESSAGE_PATH) {
            val message = String(messageEvent.data)
            showNotification(message)
        }
    }

    private fun showNotification(message: String) {
        val notification = NotificationCompat.Builder(this, Constants.NOTIF_CHANNEL_ID)
            .setContentTitle("Estado de tu beca")
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(Constants.NOTIF_ID, notification)
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                Constants.NOTIF_CHANNEL_ID,
                "Notificaciones de Beca",
                NotificationManager.IMPORTANCE_HIGH
            )
            channel.description = "Canal para notificaciones de estado de becas"
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }
}

