package com.example.idnp10.ui.theme

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.work.*
import com.example.idnp10.data.worker.PromoWorker
import java.util.concurrent.TimeUnit

@Composable
fun HomeScreen() {
    val context = LocalContext.current
    val workManager = WorkManager.getInstance(context)

    // 1. Preparamos el lanzador de permisos (para Android 13+)
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            if (isGranted) {
                Toast.makeText(context, "Permiso concedido. Intenta de nuevo.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Sin permiso no hay notificación :(", Toast.LENGTH_SHORT).show()
            }
        }
    )

    fun lanzarWorker() {
        // Configuramos el worker con 10 segundos de retraso
        val solicitudConRetraso = OneTimeWorkRequestBuilder<PromoWorker>()
            .setInitialDelay(10, TimeUnit.SECONDS)
            .build()

        workManager.enqueue(solicitudConRetraso)
        Toast.makeText(context, "Esperando 10 seg...", Toast.LENGTH_SHORT).show()
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Turismo Arequipa 🗻", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = {
            // 2. Antes de lanzar, verificamos si tenemos permiso
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val permiso = Manifest.permission.POST_NOTIFICATIONS
                if (ContextCompat.checkSelfPermission(context, permiso) == PackageManager.PERMISSION_GRANTED) {
                    lanzarWorker() // Ya tiene permiso, ejecutar.
                } else {
                    permissionLauncher.launch(permiso) // No tiene permiso, pedirlo.
                }
            } else {
                lanzarWorker() // Es Android viejo, no necesita pedir permiso.
            }
        }) {
            Text("Lanzar en 10 seg")
        }
    }
}