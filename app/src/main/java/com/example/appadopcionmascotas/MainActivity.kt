package com.example.appadopcionmascotas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.appadopcionmascotas.ui.theme.AppAdopcionMascotasTheme
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.IconButton
import androidx.compose.material3.ExperimentalMaterial3Api // Para el @OptIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.material3.Icon
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppAdopcionMascotasTheme {
                AppAdopcionMascotas()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppAdopcionMascotas() {
    val navController = rememberNavController()

    val context = LocalContext.current
    val database = ApplicantDatabase.getDatabase(context)
    val viewModelFactory = ApplicantViewModelFactory(database.applicantDao())

    // controlar el estado del drawer
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    //controla la pantalla actual para cambiar el título del TopAppBar
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val currentScreen = when (currentRoute) {
        Screen.Home.route -> Screen.Home
        Screen.Process.route -> Screen.Process
        Screen.Contact.route -> Screen.Contact
        else -> Screen.Home
    }

    ModalNavigationDrawer( // permite deslizar el menu
        drawerState = drawerState,
        drawerContent = {
            MyDrawerContent(
                navController = navController,
                closeDrawer = {
                    scope.launch { drawerState.close() }
                }
            )
        },
        gesturesEnabled = drawerState.isOpen
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(currentScreen.title) },
                    navigationIcon = { // abrir/cerrar  el Drawer
                        IconButton(onClick = {
                            scope.launch {
                                drawerState.apply {
                                    if (isClosed) open() else close()
                                }
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Filled.Menu,
                                contentDescription = "Menú lateral"
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            NavHost( // sistema de rutas, que pantalla debe de mostrar
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.padding(paddingValues)
            ) {
                // Mapeo de pantallas a Composables
                composable(Screen.Home.route) { AdopcionHome() }
                composable(Screen.Process.route) { AdoptionProcessScreen() }
                composable(Screen.Contact.route) { ContactRefugeScreen() }
                composable(Screen.ApplicantForm.route) { ApplicantFormScreen(navController, viewModelFactory) }
                composable(Screen.ApplicantList.route) { ApplicantListScreen(navController, viewModelFactory) }

                composable(Screen.ApplicantDetail.route) { backStackEntry ->
                    val applicantId = backStackEntry.arguments?.getString("applicantId")?.toInt() ?: -1
                    ApplicantDetailScreen(navController, viewModelFactory, applicantId)
                }
            }
        }
    }
}