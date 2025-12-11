package com.example.idnp10

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class TurismoApp : Application() {
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        // Esto crea el canal necesario para que las notificaciones funcionen en Android 8+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelId = "arequipa_tours_channel"
            val name = "Notificaciones de Turismo"
            val descriptionText = "Recomendaciones y ofertas en Arequipa"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(channelId, name, importance).apply {
                description = descriptionText
            }

            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager?.createNotificationChannel(channel)
        }
    }
}