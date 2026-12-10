package com.marponlac.carajofarm.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.unit.dp
import com.marponlac.proyecto_ejemplo.ui.theme.primario
import com.marponlac.proyecto_ejemplo.ui.theme.secundario
import com.marponlac.proyecto_ejemplo.ui.theme.texto

@Composable
fun Registro(modifier: Modifier){
    var nombre by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable {mutableStateOf("") }
    var passConfirm by rememberSaveable {mutableStateOf("") }
    Column(modifier.fillMaxSize().padding(70.dp).background(primario), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.padding(bottom = 20.dp)) {
            Box(Modifier.background(secundario).height(100.dp).width(300.dp), contentAlignment = Alignment.Center){
                Text("Registro", color = texto)
            }
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Campo(etiqueta = "Nombre", s = nombre) {nombre = it}
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Campo(etiqueta = "Contraseña", s = password) {password = it}
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Campo(etiqueta = "Confirmar contraseña", s = passConfirm) {passConfirm = it }
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = secundario)) {
                Text("Registrarse", color = texto)
            }
        }
        Row(Modifier.padding(bottom = 20.dp)) {
            Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = secundario)) {
                Text("Ya tienes cuenta?\nInicia sesión", color = texto)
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
        )
    )
}