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
fun PantallaDetalleMonos (navController: NavController,id:Int){
    //creamos variable mono  donde almacenar el objeto mono que se tiene que cargar segun el id que recibimos
    //el mono está en el fichero de datos en un objeto mono en el objeto JaulaMonos
    val mono = RepositorioMonos.getMonoById(id)?:return
    var offset by remember { mutableStateOf(Offset.Zero)}
    var colorFondo by remember { mutableStateOf(Color.White) }
    Column (Modifier.fillMaxSize().padding(8.dp).background(colorFondo)){
        Button(onClick={navController.popBackStack()},
            Modifier.align(Alignment.Start)
        ){
            Text("Volver")
        }
        Spacer(Modifier.height(12.dp))
        Text(mono.nombre,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align (Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.height(12.dp))
        Box(modifier = Modifier.fillMaxWidth()
                                .height(300.dp)
                                .pointerInput(Unit){
            detectTransformGestures {_,pan,zoom,rotationDelta -> offset+=pan}
        },contentAlignment = Alignment.Center){
            if (mono.ImagenUri!=null){
                Image(rememberAsyncImagePainter(mono.ImagenUri),
                    contentDescription = mono.nombre,
                    Modifier.graphicsLayer(translationX = offset.x, translationY = offset.y))
            }else{
                Image(painter = painterResource(id = mono.Imagen?:R.drawable.drill),
                contentDescription = mono.nombre,
                Modifier.graphicsLayer(translationX = offset.x, translationY = offset.y)
            )
            }

        }
        Spacer(Modifier.height(16.dp))
        Text(text = mono.descripcion, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            colorFondo = Color(
                red = Math.random().toFloat(),
                green = Math.random().toFloat(),
                blue = Math.random().toFloat(),
                alpha = 1f
            )
        }) {
            Text(text = "cambiar color de fondo")
        }
    }
}