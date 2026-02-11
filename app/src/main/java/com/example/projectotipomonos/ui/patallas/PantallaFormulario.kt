package com.example.projectotipomonos.ui.patallas

import android.net.Uri
import android.widget.Space
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.ActivityNavigatorExtras
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.projectotipomonos.data.Mono
import com.example.projectotipomonos.data.RepositorioMonos

@Composable
fun PantallaFormulario(navController: NavController){
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var imagenUri by remember { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent()) {
        uri: Uri? ->imagenUri=uri
    }
    Column(Modifier.padding(16.dp)) {
        Text("Registro de nueva especie de mono",style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = nombre,
            onValueChange = {nombre=it},
            label={Text("Nombre del mono")},
            isError = nombre.isBlank()

        )
        Spacer(Modifier.height(8.dp))
        Button(onClick = {launcher.launch("image/*")}) {
            Text("Seleccionar Imagen")
        }
        imagenUri?.let {
            Spacer(Modifier.height(8.dp))
            Image(
                painter = rememberAsyncImagePainter(it),
                contentDescription = "Imagen Seleccionada",
                Modifier.fillMaxWidth().height(200.dp)
            )
        }
        OutlinedTextField(
            value = descripcion,
            onValueChange = {descripcion=it},
            label={Text("Descripción")},
            isError = descripcion.isBlank()
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            if(nombre.isNotBlank() && descripcion.length>=10){
                val nuevoMono= Mono(
                    id = RepositorioMonos.JaulaDeMonos.size+1,
                    nombre = nombre,
                    Imagen = null,
                    ImagenUri = imagenUri,
                    descripcion = descripcion,
                )
                RepositorioMonos.agregarMono(nuevoMono)
                navController.navigate("zoo")
            }else{
                navController.popBackStack()
            }
        }) {Text("Guardar")}
    }
}