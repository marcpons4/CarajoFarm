package com.marponlac.carajofarm.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.marponlac.carajofarm.R
import com.marponlac.carajofarm.ui.theme.primario
import com.marponlac.carajofarm.ui.theme.secundario
import com.marponlac.carajofarm.ui.theme.texto

@Composable
fun Registro(navController: NavController, viewModel: UsuarioViewModel){
    Column(Modifier.fillMaxSize().padding(start = 30.dp, end = 30.dp, top = 60.dp, bottom = 90.dp).background(primario), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.padding(bottom = 20.dp)) {
            Box(Modifier.background(secundario).height(100.dp).width(300.dp), contentAlignment = Alignment.Center){
                Text("Registro", color = texto, style = MaterialTheme.typography.headlineLarge)
            }
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Campo(etiqueta = "Nombre", s = viewModel.nombre, onUserChange = {viewModel.actualizarNombre(it)})
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Campo(etiqueta = "Contraseña", s = viewModel.password, onUserChange = {viewModel.actualizarPassword(it)})
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Campo(etiqueta = "Confirmar contraseña", s = viewModel.confirmarPassword, onUserChange = {viewModel.actualizarConfirmarPassword(it)})
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Button(onClick = {
                navController.navigate(Pantalla.Home.ruta)
                             }, colors = ButtonDefaults.buttonColors(containerColor = secundario), modifier = Modifier.width(190.dp).height(50.dp)) {
                Text("Registrarse", color = texto, style = MaterialTheme.typography.bodyMedium)
            }
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Button(onClick = {
                navController.navigate(Pantalla.Login.ruta)
                             }, colors = ButtonDefaults.buttonColors(containerColor = secundario), modifier = Modifier.width(190.dp)) {
                Text("Ya tienes cuenta?\nInicia sesión", color = texto, style = MaterialTheme.typography.bodyMedium)
            }
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Box(Modifier.background(secundario).size(70.dp)
                .border(border = BorderStroke(1.dp, texto)), contentAlignment = Alignment.Center){
                Image(painter = painterResource(R.drawable.google), contentDescription = "Google", modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                    contentScale = ContentScale.Fit)
            }
            Spacer(Modifier.padding(15.dp))
            Box(Modifier.background(secundario).size(70.dp)
                .border(border = BorderStroke(1.dp, texto)), contentAlignment = Alignment.Center){
                Button(onClick = {}) {
                    Image(painter = painterResource(R.drawable.facebook), contentDescription = "Facebook", modifier = Modifier
                        .fillMaxSize()
                    )
                }

            }
            Spacer(Modifier.padding(15.dp))
            Box(Modifier.background(secundario).size(70.dp)
                .border(border = BorderStroke(1.dp, texto)), contentAlignment = Alignment.Center){
                Image(painter = painterResource(R.drawable.apple_mono), contentDescription = "Apple", modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                    contentScale = ContentScale.Fit)
            }
        }
    }
}

@Composable
fun Campo(etiqueta :  String, s : String, onUserChange : (String) -> Unit){
    TextField(value = s, onValueChange = {onUserChange(it)},
        label = { Text(etiqueta, color = texto) },
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = secundario,
            focusedContainerColor = secundario
        ), shape = RoundedCornerShape(size = 10.dp)
    )
}