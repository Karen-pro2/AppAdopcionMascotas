package com.example.appadopcionmascotas
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Policy // Usamos Policy como ejemplo para Proceso de Adopción
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.material.icons.filled.ListAlt

@Composable
fun MyDrawerContent(
    navController: NavController,
    closeDrawer: () -> Unit // Función para cerrar el Drawer
) {
    // Contenido del Drawer
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(280.dp)
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Color(0xFF4C8550)),
            contentAlignment = Alignment.Center
        ) {
            Text("Menú Mascotas", color = Color.White, style = MaterialTheme.typography.headlineMedium)
        }

        val screens = listOf(Screen.Home, Screen.Process, Screen.Contact, Screen.ApplicantForm, Screen.ApplicantList)
        screens.forEach { screen ->
            NavigationDrawerItem(
                label = { Text(screen.title) },
                icon = {
                    val icon = when (screen) {
                        Screen.Home -> Icons.Filled.Pets
                        Screen.Process -> Icons.Filled.Policy
                        Screen.Contact -> Icons.Filled.LocationOn
                        Screen.ApplicantForm -> Icons.Filled.Description
                        Screen.ApplicantList -> Icons.Filled.ListAlt
                        else -> Icons.Filled.Edit
                    }
                    Icon(icon, contentDescription = screen.title)
                },
                selected = navController.currentDestination?.route == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                    closeDrawer()
                }
            )
        }
    }
}