package com.marponlac.carajofarm

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex

@Composable
fun FilaCarrusel(fotos : List<Int>, haciaIzquierda : Boolean){
    val ancho = fotos.size * 192f // 180 + 12 = 192f

    val animacion = rememberInfiniteTransition(label = "fila")

    val x by animacion.animateFloat(
        initialValue = if (haciaIzquierda) 0f else -ancho,
        targetValue = if (haciaIzquierda) -ancho else 0f,
        animationSpec = infiniteRepeatable(tween(15000, easing = LinearEasing)),
        label = "x"
    )

    Row(modifier = Modifier
        .wrapContentWidth(Alignment.Start, unbounded = true)
        .offset(x = x.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        (fotos + fotos + fotos).forEach { foto ->
            Image(
                painter = painterResource(foto),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(180.dp)
                    .clip(shape = RoundedCornerShape(16.dp))
            )
        }
    }
}

/*@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FilaCarruselPreview(){
    Column(Modifier.fillMaxSize().rotate(-20f).padding(top = 70.dp)) {
        Row() {
            FilaCarrusel(listOf(R.drawable.aceite, R.drawable.cerezas, R.drawable.licor, R.drawable.huevo), haciaIzquierda = true)
        }
        Spacer(Modifier.padding(50.dp))
        Row() {
            FilaCarrusel(listOf(R.drawable.aceite, R.drawable.cerezas, R.drawable.licor, R.drawable.huevo), haciaIzquierda = false)
        }
        Spacer(Modifier.padding(50.dp))
        Row() {
            FilaCarrusel(listOf(R.drawable.aceite, R.drawable.cerezas, R.drawable.licor, R.drawable.huevo), haciaIzquierda = true)
        }
    }}
*/

@Composable
fun FondoCarrusel(modifier: Modifier){
    var usuario by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().background(Color.Black)){
        Column(Modifier.zIndex(-1f)) {
            Spacer(Modifier.padding(top = 60.dp))
            Row(Modifier.rotate(-20f)) {
                FilaCarrusel(listOf(R.drawable.aceite, R.drawable.cerezas, R.drawable.licor, R.drawable.huevo), haciaIzquierda = true)
            }
            Spacer(Modifier.padding(50.dp))
            Row(Modifier.rotate(-20f)) {
                FilaCarrusel(listOf(R.drawable.aceite, R.drawable.cerezas, R.drawable.licor, R.drawable.huevo), haciaIzquierda = false)
            }
            Spacer(Modifier.padding(50.dp))
            Row(Modifier.rotate(-20f)) {
                FilaCarrusel(listOf(R.drawable.aceite, R.drawable.cerezas, R.drawable.licor, R.drawable.huevo), haciaIzquierda = true)
            }
        }
        Box(Modifier.zIndex(1f).background(Color.White).size(350.dp), contentAlignment = Alignment.Center){
            Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Row() {
                    Text("LOGIN", color = Color.Black)
                }
                Spacer(Modifier.padding(15.dp))
                Row() {
                    TextField(value = usuario, onValueChange = {usuario = it}, label = {Text("Usuario")})
                }
                Spacer(Modifier.padding(15.dp))
                Row() {
                    TextField(value = password, onValueChange = {password = it}, label = {Text("Contraseña")})
                }
                Spacer(Modifier.padding(15.dp))
                Row() {
                    Button(onClick = {}) {
                        Text("Login")
                    }
                }
            }
        }
    }
}