package com.example.projectotipomonos.ui.patallas

import android.widget.Button
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.projectotipomonos.MonosApp
import com.example.projectotipomonos.R
import com.example.projectotipomonos.data.RepositorioMonos

@Composable
fun PantallaDetalleMonos(navController: NavController, id: Int) {
    val mono = RepositorioMonos.getMonoById(id) ?: return

    // Estados para la transformación
    var offset by remember { mutableStateOf(Offset.Zero) }
    var scale by remember { mutableStateOf(1f) } // Estado para el zoom

    var colorFondo by remember { mutableStateOf(Color.White) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(8.dp)
            .background(colorFondo)
    ) {
        Button(
            onClick = { navController.popBackStack() },
            Modifier.align(Alignment.Start)
        ) {
            Text("Volver")
        }

        Spacer(Modifier.height(12.dp))

        Text(
            mono.nombre,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp) // Aumentado un poco para mejor visualización
                .pointerInput(Unit) {
                    // Detectar doble toque para resetear zoom y posición
                    detectTapGestures(
                        onDoubleTap = {
                            scale = 1f
                            offset = Offset.Zero
                        }
                    )
                }
                .pointerInput(Unit) {
                    // Detectar zoom (pinza) y desplazamiento (pan)
                    detectTransformGestures { _, pan, zoom, _ ->
                        scale = (scale * zoom).coerceIn(1f, 5f) // Limita el zoom entre 1x y 5x
                        offset += pan
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            val modifierGrafico = Modifier.graphicsLayer(
                scaleX = scale,
                scaleY = scale,
                translationX = offset.x,
                translationY = offset.y
            )
            if (mono.ImagenUri != null) {
                Image(
                    painter = rememberAsyncImagePainter(mono.ImagenUri),
                    contentDescription = mono.nombre,
                    modifier = modifierGrafico
                )
            } else {
                Image(
                    painter = painterResource(id = mono.Imagen ?: R.drawable.drill),
                    contentDescription = mono.nombre,
                    modifier = modifierGrafico
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = mono.descripcion,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                colorFondo = Color(
                    red = (0..100).random() / 100f,
                    green = (0..100).random() / 100f,
                    blue = (0..100).random() / 100f,
                    alpha = 1f
                )
            },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = "Cambiar color de fondo")
        }
    }
}