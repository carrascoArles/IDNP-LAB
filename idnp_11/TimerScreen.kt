package com.example.idnp_11

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun TimerScreen(
    onStart: () -> Unit,
    onPause: () -> Unit,
    onReset: () -> Unit,
    getElapsedTime: () -> Int,
    isRunning: () -> Boolean
) {
    var elapsedTime by remember { mutableStateOf(0) }
    var running by remember { mutableStateOf(false) }

    // Actualizar UI cada segundo
    LaunchedEffect(key1 = Unit) {
        while (true) {
            delay(250) // Actualizar más frecuentemente para mejor respuesta
            elapsedTime = getElapsedTime()
            running = isRunning()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F7FA)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Título
            Text(
                text = "Temporizador",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B)
            )

            Text(
                text = "Con notificación persistente",
                fontSize = 16.sp,
                color = Color(0xFF64748B),
                modifier = Modifier.padding(top = 8.dp, bottom = 48.dp)
            )

            // Display del tiempo
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF6366F1)
                ),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(48.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = formatTime(elapsedTime),
                        fontSize = 56.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 4.sp
                    )
                }
            }

            // Estado
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (running) Color(0xFFDCFCE7) else Color(0xFFF3F4F6)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Estado:",
                        fontSize = 16.sp,
                        color = Color(0xFF64748B)
                    )
                    Text(
                        text = if (running) "▶ En ejecución" else "⏸ Pausado",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (running) Color(0xFF16A34A) else Color(0xFF64748B)
                    )
                }
            }

            // Botones de control
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Botón Iniciar/Pausar
                Button(
                    onClick = {
                        if (running) onPause() else onStart()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(64.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (running) Color(0xFFF97316) else Color(0xFF10B981)
                    )
                ) {
                    Text(
                        text = if (running) "⏸ Pausar" else "▶ Iniciar",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // Botón Reiniciar
                Button(
                    onClick = onReset,
                    modifier = Modifier
                        .height(64.dp)
                        .width(80.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6B7280)
                    )
                ) {
                    Text(
                        text = "↻",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

fun formatTime(seconds: Int): String {
    val hrs = seconds / 3600
    val mins = (seconds % 3600) / 60
    val secs = seconds % 60
    return String.format("%02d:%02d:%02d", hrs, mins, secs)
}
