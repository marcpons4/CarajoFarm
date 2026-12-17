package com.marponlac.carajofarm.ui

import androidx.compose.foundation.background
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.marponlac.carajofarm.R
import com.marponlac.carajofarm.ui.theme.primario
import com.marponlac.carajofarm.ui.theme.secundario

@Composable
fun BarraNavegacion(navController: NavController){
    NavigationBar(containerColor = primario){
        //Primer Item
        NavigationBarItem(
            selected = false,
            onClick = {navController.navigate(Pantalla.Home.ruta)},
            icon = {Icon(painter = painterResource(R.drawable.outline_home_24),
                contentDescription = "")},
            label = { Text("Inicio") },
            alwaysShowLabel = true,
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.Black,
                selectedTextColor = Color.Black,
                indicatorColor = secundario,
                unselectedIconColor = Color.Black,
                unselectedTextColor = Color.Black,
                disabledIconColor = Color.Gray,
                disabledTextColor = Color.Gray
            )
        )
        //Segundo Item
        NavigationBarItem(
            selected = false,
            onClick = {navController.navigate(Pantalla.Menu.ruta)},
            icon = {Icon(painter = painterResource(R.drawable.outline_menu_24),
                contentDescription = "")},
            label = { Text("Menú") },
            alwaysShowLabel = true,
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.Black,
                selectedTextColor = Color.Black,
                indicatorColor = secundario,
                unselectedIconColor = Color.Black,
                unselectedTextColor = Color.Black,
                disabledIconColor = Color.Gray,
                disabledTextColor = Color.Gray
            )
        )
        //Tercer Item
        NavigationBarItem(
            selected = false,
            onClick = {navController.navigate(Pantalla.Perfil.ruta)},
            icon = {Icon(painter = painterResource(R.drawable.outline_person_24),
                contentDescription = "")},
            label = { Text("Perfil") },
            alwaysShowLabel = true,
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.Black,
                selectedTextColor = Color.Black,
                indicatorColor = secundario,
                unselectedIconColor = Color.Black,
                unselectedTextColor = Color.Black,
                disabledIconColor = Color.Gray,
                disabledTextColor = Color.Gray
            )
        )
    }
}