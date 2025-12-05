package com.example.mi_planta

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.runtime.remember
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

@OptIn(androidx.compose.ui.ExperimentalComposeUiApi::class)
@Composable
fun PantallaCrecimiento(viewModel: PlantaViewModel) {

    val etapa by viewModel.etapa
    val context = LocalContext.current


    val exoPlayer = remember {
        ExoPlayer.Builder(context).build()
    }

    LaunchedEffect(etapa) {
        try {
            val videoName = when (etapa) {
                1 -> "raices"
                2 -> "brote"
                3 -> "plantajoven"
                4 -> "planta"
                else -> "raices"
            }

            val videoUri = "android.resource://${context.packageName}/raw/$videoName"

            exoPlayer.apply {
                stop()
                clearMediaItems()
                setMediaItem(MediaItem.fromUri(videoUri))
                repeatMode = ExoPlayer.REPEAT_MODE_ALL
                playWhenReady = true
                prepare()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // 🖼️ Imagen de fondo
        Image(
            painter = painterResource(id = R.drawable.pixelwall),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = exoPlayer
                    useController = false
                }
            },
            modifier = Modifier.fillMaxSize(),
            update = { }
        )


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {


            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🌿 Evolución de tu planta",
                    fontSize = 26.sp,
                    color = Color(0xFF2D5016),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))


                val textoEtapa = when (etapa) {
                    1 -> "Etapa 1 — Semilla 🌰"
                    2 -> "Etapa 2 — Brote 🌱"
                    3 -> "Etapa 3 — Planta Joven 🌿"
                    4 -> "Etapa 4 — Planta Adulta 🌳"
                    else -> "Sin tareas completadas"
                }

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.9f)
                    ),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Text(
                        text = textoEtapa,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(16.dp),
                        color = Color(0xFF2D5016) // Verde oscuro
                    )
                }
            }


            Button(
                onClick = {
                    viewModel.etapa.value = (viewModel.etapa.value + 1).coerceAtMost(4)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6B8E23)
                )
            ) {
                Text("Avanzar etapa", fontSize = 18.sp)
            }
        }
    }
}