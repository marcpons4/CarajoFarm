package com.marponlac.carajofarm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.marponlac.carajofarm.ui.BarraNavegacion
import com.marponlac.carajofarm.ui.CarajoFarmMain
import com.marponlac.carajofarm.ui.theme.CarajoFarm_Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarajoFarm_Theme {
                val navController = rememberNavController()
                val backStackEntry by navController.currentBackStackEntryAsState()
                val rutaActual = backStackEntry?.destination?.route
                Scaffold( modifier = Modifier.fillMaxSize(), bottomBar = { if (rutaActual != "registro" && rutaActual != "login"){
                    BarraNavegacion(navController)
                } } ) {
                    innerPadding ->
                    CarajoFarmMain(modifier = Modifier.padding(innerPadding))
                    //FondoCarrusel(modifier = Modifier.padding(innerPadding))
                    //Login(modifier = Modifier.padding(innerPadding))
                    //Registro(modifier = Modifier.padding(innerPadding))
                    //Tragaperras(modifier = Modifier.padding(innerPadding))
                    //DiceGame(modifier = Modifier.padding(innerPadding))
                    //Ejercicio10(modifier = Modifier.padding(innerPadding))
                    //Ejercicio9(modifier = Modifier.padding(innerPadding))
                    //Ejercicio8(modifier = Modifier.padding(innerPadding))
                    //Ejercicio7(modifier = Modifier.padding(innerPadding))
                    //Ejercicio6(modifier = Modifier.padding(innerPadding))
                    //Ejercicio5(modifier = Modifier.padding(innerPadding))
                    //Ejercicio4(modifier = Modifier.padding(innerPadding))
                    //Ejercicio2(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hola, me llamo $name!",
        modifier = modifier,
        Color.Blue,
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold

    )
}
@Composable
fun Ejercicio2(modifier: Modifier){
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        Button(onClick = {}) {
            Greeting(name = "Marc")
        }
    }
}

@Composable
fun Ejercicio4(modifier: Modifier){
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Ana García", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.padding(5.dp))
        Text("2º DAM", fontSize = 20.sp)
        Spacer(Modifier.padding(5.dp))
        Text("Valencia", fontSize = 20.sp)
        Spacer(Modifier.padding(5.dp))
    }
}
@Composable
fun Ejercicio5(modifier: Modifier){
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            CajasSemaforo(Color.Red)
            Spacer(Modifier.padding(10.dp))
            CajasSemaforo(Color(0xFFFF9800))
            Spacer(Modifier.padding(10.dp))
            CajasSemaforo(Color(0xFF297A29))
        }
        Spacer(Modifier.padding(20.dp))
        Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            CajasSemaforo(Color.Red)
            Spacer(Modifier.padding(10.dp))
            CajasSemaforo(Color(0xFFFF9800))
            Spacer(Modifier.padding(10.dp))
            CajasSemaforo(Color(0xFF297A29))
        }
    }

}

@Composable
fun CajasSemaforo(color : Color){
    Box(modifier = Modifier.size(80.dp).background(color, CircleShape))
}

@Composable
fun Ejercicio6(modifier : Modifier){
    Column(modifier.fillMaxSize()) {
        Box(Modifier.size(200.dp).background(Color.Blue)){
            Text("OFERTA", color = Color.White)
            Text("-20 %", color = Color.Yellow, fontSize = 30.sp, modifier = Modifier.align(Alignment.Center))
        }

    }


}

@Composable
fun Ejercicio7(modifier: Modifier){
    Column(modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.padding(120.dp))
        Text("MiApp", fontSize = 60.sp, color = Color(0xFF673AB7), fontWeight = FontWeight.Bold)
        Spacer(Modifier.padding(5.dp))
        Text("Organiza tus tareas del día"/*, fontSize = 20.sp*/)
        Spacer(Modifier.padding(100.dp))
        Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7)), modifier = Modifier.width(340.dp)) {
            Text("Iniciar sesión")
        }
        Spacer(Modifier.padding(5.dp))
        OutlinedButton(onClick = {}, colors = ButtonDefaults.buttonColors(contentColor = Color(0xFF673AB7), containerColor = Color.White), border = BorderStroke(width = 1.dp, color = Color.Black), modifier = Modifier.width(340.dp)) {
            Text("Crear cuenta")
        }
        Spacer(Modifier.padding(5.dp))
        TextButton(onClick = {}, colors = ButtonDefaults.buttonColors(contentColor = Color(0xFF673AB7), containerColor = Color.White)) {
            Text("Continuar como invitado")
        }
    }
}
@Composable
fun Ejercicio8(modifier: Modifier){
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.background(Color.LightGray, shape = RoundedCornerShape(20.dp)).height(250.dp).width(350.dp)){
            Row(Modifier.fillMaxSize().padding(20.dp)) {
                Text("¿Eliminar el archivo?", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
            }
            Row(Modifier.fillMaxSize().padding(20.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Start) {
                Text("Se borrará <<foto_playa.jpg>>.\nEsta acción no se puede deshacer.")
            }
            Row(Modifier.fillMaxSize().padding(10.dp), verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.End) {
                TextButton(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.DarkGray)) {
                    Text("Cancelar")
                }
                Spacer(Modifier.padding(5.dp))
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
                    Text("Eliminar")
                }
            }
        }
    }
}

@Composable
fun Ejercicio9(modifier: Modifier){
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
        Row() {
            Image(
                painter = painterResource(
                    R.drawable.ic_android_black_24dp
                ),
                contentDescription = "android",
                modifier = Modifier.height(300.dp).width(300.dp),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(Modifier.padding(20.dp))
        Row() {
            Text("Auriculares inalámbricos",
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold)
        }
        Spacer(Modifier.padding(20.dp))
        Row() {
            Text("49,99€", fontSize = 28.sp, color = Color(0xFF258F2E))
        }
        Spacer(Modifier.padding(20.dp))
        Row() {
            Text("Sonido envolvente, 30 horas de\n batería y cancelación de ruido.")
        }
        Spacer(Modifier.padding(20.dp))
        Row() {
            Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7), contentColor = Color.White)) {
                Text("Comprar")
            }
            Spacer(Modifier.padding(10.dp))
            OutlinedButton(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color(0xFF673AB7))) {
                Text("Favorito")
            }
        }
    }
}

@Composable
fun BotonMoradosCalculadora(numero : String){
    Button(onClick = {},
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7), contentColor = Color.White),
        modifier = Modifier.height(45.dp).width(80.dp)
    ) {
        Text(numero, fontSize = 20.sp)
    }
    Spacer(Modifier.padding(end = 8.dp, start = 8.dp, top = 20.dp, bottom = 40.dp))
}

@Composable
fun BotonGrisesCalculadora(simbolo: String){
    Button(onClick = {},
        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray,
            contentColor = Color.Black),
        modifier = Modifier.height(45.dp).width(80.dp)
    ) {
        Text(simbolo, fontSize = 20.sp)
    }
    Spacer(Modifier.padding(end = 8.dp, start = 8.dp, top = 20.dp, bottom = 40.dp))
}
@Composable
fun Ejercicio10(modifier : Modifier){
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(Modifier.align(Alignment.End).padding(end = 30.dp)) {
            Text("0", fontSize = 80.sp)
        }
        Row() {
            BotonMoradosCalculadora("7")
            BotonMoradosCalculadora("8")
            BotonMoradosCalculadora("9")
            BotonGrisesCalculadora("/")
        }
        Row() {
            BotonMoradosCalculadora("4")
            BotonMoradosCalculadora("5")
            BotonMoradosCalculadora("6")
            BotonGrisesCalculadora("X")
        }
        Row() {
            BotonMoradosCalculadora("1")
            BotonMoradosCalculadora("2")
            BotonMoradosCalculadora("3")
            BotonGrisesCalculadora("-")
        }
        Row() {
            BotonMoradosCalculadora("0")
            BotonMoradosCalculadora(".")
            BotonMoradosCalculadora("=")
            BotonGrisesCalculadora("+")
        }
    }
}

@Composable
fun DiceGame(modifier: Modifier){
    var nombre by rememberSaveable { mutableStateOf("dice_1") }
    var ruta = "R.drawable."
    var resultado by rememberSaveable {mutableStateOf(1) }
    var imagen : Int = R.drawable.dice_1
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        if (resultado == 1){
            imagen = R.drawable.dice_1
        }else if (resultado == 2){
            imagen = R.drawable.dice_2
        }else if (resultado == 3){
            imagen = R.drawable.dice_3
        }else if (resultado == 4){
            imagen = R.drawable.dice_4
        }else if (resultado == 5){
            imagen = R.drawable.dice_5
        }else if (resultado == 6){
            imagen = R.drawable.dice_6
        }
        Image(
            painter = painterResource(imagen),
            contentDescription = "dado 1",
            modifier = Modifier.size(250.dp)
        )
        Spacer(Modifier.padding(15.dp))
        Button(onClick = {resultado = (1 .. 6).random()}) {
            Text("PLAY", fontSize = 60.sp)
        }
        Text("Ha salido el número $resultado", fontSize = 40.sp)
    }
}


@Composable
fun Tragaperras(modifier: Modifier){
    var number1 by rememberSaveable {mutableStateOf(0) }
    var number2 by rememberSaveable {mutableStateOf(0) }
    var number3 by rememberSaveable {mutableStateOf(0) }
    var imagen1 : Int = R.drawable.cereza
    var imagen2 : Int = R.drawable.limon
    var imagen3: Int = R.drawable.naranja

    Column(modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Row() {
            Box(Modifier.size(100.dp)){
                if (number1 == 1){
                    imagen1 = R.drawable.cereza
                }else if (number1 == 2){
                    imagen1 = R.drawable.estrella
                }else if (number1 == 3){
                    imagen1 = R.drawable.limon
                }else if (number1 == 4){
                    imagen1 = R.drawable.naranja
                }else if (number1 == 5){
                    imagen1 = R.drawable.siete
                }
                Image(painter = painterResource(imagen1),
                    contentDescription = "imagen"
                )
            }
            Box(Modifier.size(100.dp)){
                if (number2 == 1){
                    imagen2 = R.drawable.cereza
                }else if (number2 == 2){
                    imagen2 = R.drawable.estrella
                }else if (number2 == 3){
                    imagen2 = R.drawable.limon
                }else if (number2 == 4){
                    imagen2 = R.drawable.naranja
                }else if (number2 == 5){
                    imagen2 = R.drawable.siete
                }
                Image(painter = painterResource(imagen2),
                    contentDescription = "imagen"
                )
            }
            Box(Modifier.size(100.dp)){
                if (number3 == 1){
                    imagen3 = R.drawable.cereza
                }else if (number3 == 2){
                    imagen3 = R.drawable.estrella
                }else if (number3 == 3){
                    imagen3 = R.drawable.limon
                }else if (number3 == 4){
                    imagen3 = R.drawable.naranja
                }else if (number3 == 5){
                    imagen3 = R.drawable.siete
                }
                Image(painter = painterResource(imagen3),
                    contentDescription = "imagen"
                )
            }
        }
        Spacer(Modifier.padding(15.dp))
        Row() {
            Button(onClick = {number1 = (1 .. 5).random(); number2 = (1 .. 5).random(); number3 = (1 .. 5).random()}) {
                Text("TIRAR", style = MaterialTheme.typography.headlineLarge, fontSize = 60.sp, fontWeight = FontWeight.ExtraBold, color = Color.Green)
            }
        }
        Spacer(Modifier.padding(20.dp))
        if (number1 == number2 && number2 == number3 && number1!=0){
            Row() {
                Text("PREMIO", fontSize = 80.sp)
            }

    }
        }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CarajoFarm_Theme {
        Greeting("Android")
    }
}