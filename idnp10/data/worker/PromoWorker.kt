package com.example.idnp10.data.worker

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlin.random.Random

class PromoWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    // ESTO ES LO QUE SE EJECUTA EN SEGUNDO PLANO
    override suspend fun doWork(): Result {
        return try {
            // 1. CUMPLIR REQUISITO: Mostrar LOG
            Log.d("ArequipaWorker", "¡TAREA EN SEGUNDO PLANO EJECUTADA CON ÉXITO!")

            // 2. EXTRA: Mostrar Notificación visual
            showNotification()

            Result.success()
        } catch (e: Exception) {
            Log.e("ArequipaWorker", "Falló la tarea", e)
            Result.failure()
        }
    }

    private fun showNotification() {
        val context = applicationContext
        val channelId = "arequipa_tours_channel"
        val notificationId = Random.nextInt()

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Intent genérico para abrir la app al tocar la notificación
        var intent = context.packageManager.getLaunchIntentForPackage(context.packageName)
        if (intent == null) intent = Intent()
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_IMMUTABLE
        )

        // Textos aleatorios para simular una app real
        val mensaje = listOf(
            "Oferta: 2x1 en Colca",
            "Visita el Misti mañana",
            "¿Probaste el Queso Helado?",
            "Ruta del Sillar disponible"
        ).random()

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Turismo Arequipa 🗻")
            .setContentText(mensaje)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        notificationManager.notify(notificationId, builder.build())
    }
}