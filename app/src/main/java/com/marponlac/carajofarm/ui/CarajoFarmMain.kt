package com.marponlac.carajofarm.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Pantalla(val ruta: String) {
    object Login : Pantalla("login")
    object Registro : Pantalla("registro")
    object Home : Pantalla("home")
    object Perfil : Pantalla("perfil")
    object Menu : Pantalla("menu")
}

class UsuarioViewModel(private val savedStateHandle: SavedStateHandle) :
    ViewModel() {
    // Usamos MutableState para que Compose pueda reaccionar a los cambios
    var nombre by mutableStateOf(savedStateHandle["nombre"] ?: "")
        private set
    var email by mutableStateOf(savedStateHandle["email"] ?: "")
        private set
    var password by mutableStateOf(savedStateHandle["password"] ?: "")
    var confirmarPassword by mutableStateOf(savedStateHandle["confirmarpassword"] ?: "")
    fun actualizarNombre(valor: String) {
        nombre = valor
        savedStateHandle["nombre"] = valor
    }
    fun actualizarEmail(valor: String) {
        email = valor
        savedStateHandle["email"] = valor
    }
    fun actualizarPassword(valor: String) {
        password = valor
        savedStateHandle["password"] = valor
    }
    fun actualizarConfirmarPassword(valor: String) {
        confirmarPassword = valor
        savedStateHandle["confirmarpassword"] = valor
    }
}


@Composable
fun CarajoFarmMain(modifier: Modifier) {
    val navController = rememberNavController()
    val viewModel: UsuarioViewModel = viewModel()
    NavHost(navController, startDestination = Pantalla.Login.ruta) {
        composable(Pantalla.Login.ruta) {
            Login(navController, viewModel)
        }
        composable(Pantalla.Registro.ruta){
            Registro(navController, viewModel)
        }
        composable(Pantalla.Home.ruta) {
            Home(navController, viewModel)
        }
        composable (Pantalla.Perfil.ruta){
            Perfil(navController, viewModel)
        }
        composable(Pantalla.Menu.ruta){
            Menu(navController, viewModel)
        }
    }
}