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
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.IconButton
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.FloatingActionButton
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Delete



sealed class Screen(val route: String, val title: String) {
    // Rutas de las 3 pantallas principales
    object Home : Screen("home", "Adopciones Disponibles")
    object Process : Screen("process", "Proceso de Adopción")
    object Contact : Screen("contact", "Contacto y Refugios")
    object ApplicantForm : Screen("applicant_form", "Formulario de Solicitud")
    object ApplicantList : Screen("applicant_list", "Gestión de Solicitudes")
    object ApplicantDetail : Screen("applicant_detail/{applicantId}", "Detalle de Solicitud") {
        fun createRoute(applicantId: Int) = "applicant_detail/$applicantId"
    }
}

@Composable
fun AdopcionHome() {
    // Lista de mascotas
    val mascotas : List<Triple<String, String, Int>> = listOf(
        Triple("Max", "Perro | 2 años | Energético", R.drawable.peque),
        Triple("Luna", "Gata | 1 año | Tranquila", R.drawable.luna),
        Triple("Rocky", "Perro | 5 años | Cariñoso", R.drawable.ojos),
        Triple("Toby", "Perro | 8 meses | Juguetón", R.drawable.pug),
            Triple("Michi", "Gata | 3 años | Independiente", R.drawable.gatito),
        Triple("Bolt", "Perro | 4 años | Veloz", R.drawable.sisi),
        Triple("Nala", "Gata | 1 año | Curiosa", R.drawable.jeje)

    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFB5D4B7))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "¡En busca de un hogar!",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(contentPadding = PaddingValues(bottom = 16.dp)) {
            items(mascotas) { (nombre, detalles, imagenId) ->
                MascotaCard(nombre = nombre, detalles = detalles, imageResId = imagenId)
            }
        }
    }
}


@Composable
fun MascotaCard(nombre: String, detalles: String, @DrawableRes imageResId: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(nombre, style = MaterialTheme.typography.titleLarge)
                Text(detalles, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            }
            IconButton(onClick = { /* Navegar a detalles */ }) {
                Icon(Icons.Filled.ArrowForward, contentDescription = "Ver más")
            }
        }
    }
}

@Composable
fun AdoptionProcessScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F7FA))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Guía: 4 Pasos para Adoptar",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        ProcessStep(
            number = 1,
            title = "Solicitud Inicial",
            description = "Llena nuestro formulario online para contarnos sobre tu hogar."
        )
        Divider(Modifier.padding(vertical = 12.dp))

        ProcessStep(
            number = 2,
            title = "Entrevista y Evaluación",
            description = "Te llamaremos para conocernos y asegurar la mejor adopción."
        )
        Divider(Modifier.padding(vertical = 12.dp))

        ProcessStep(
            number = 3,
            title = "Visita al Refugio",
            description = "Conoce a la mascota elegida y pasa tiempo con ella."
        )
        Divider(Modifier.padding(vertical = 12.dp))

        ProcessStep(
            number = 4,
            title = "Firma y Bienvenida",
            description = "Firma el contrato de adopción y lleva a tu nuevo amigo a casa."
        )

        Spacer(Modifier.height(24.dp))
        Text(
            text = "Documentación Requerida",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        RequisiteItem("Identificación oficial vigente.")
        RequisiteItem("Comprobante de domicilio (no mayor a 3 meses).")
        RequisiteItem("Ser mayor de 18 años.")
        RequisiteItem("Fotos del hogar (interior y exterior).")

        Spacer(Modifier.height(28.dp))
        Button(
            onClick = { /* Acción para ir al formulario */ },
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Text("Iniciar Solicitud Ahora")
        }
    }
}

@Composable
fun RequisiteItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = "Requisito",
            tint = Color(0xFF4C8550),
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun ProcessStep(number: Int, title: String, description: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number.toString(),
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
        }
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(description, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        }
    }
}

@Composable
fun ContactRefugeScreen() {
    var emailInput by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFDE7))
            .padding(24.dp)
    ) {
        Text(
            text = "Información de Contacto",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF8D6E63),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                ContactItem(Icons.Filled.Phone, "Teléfono", "+52 477 ADOPTA")
                ContactItem(Icons.Filled.Email, "Correo Electrónico", "adoptainfo@gmail.com")
                ContactItem(Icons.Filled.AccessTime, "Horario", "Lun-Vie: 10:00 - 18:00")
            }
        }

        Text(
            text = "Obtener más información",
            style = MaterialTheme.typography.titleLarge,
            color = Color(0xFF8D6E63),
            modifier = Modifier.padding(bottom = 12.dp, top = 8.dp)
        )

        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            label = { Text("Tu correo electrónico") },
            placeholder = { Text("ingresa@gmail.com") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF8D6E63),
                focusedLabelColor = Color(0xFF8D6E63),
                unfocusedBorderColor = Color.Gray
            ),
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )

        Button(
            onClick = {
                if (emailInput.isNotBlank()) {
                    println("Solicitud de información enviada para: $emailInput")
                    emailInput = ""
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF8D6E63),
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth(0.9f).align(Alignment.CenterHorizontally)
        ) {
            Text("Enviar Correo")
        }
        Spacer(Modifier.height(24.dp))

        Text(
            text = "Refugios Asociados (Ubicaciones)",
            style = MaterialTheme.typography.titleLarge,
            color = Color(0xFF8D6E63),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn {
            item {
                Text("Refugio Central 'La Huella'", style = MaterialTheme.typography.bodyLarge)
                Text("Av. Principal #123, Ciudad León", color = Color.Gray, modifier = Modifier.padding(bottom = 8.dp))
            }
            item {
                Text("Santuario Patitas Felices", style = MaterialTheme.typography.bodyLarge)
                Text("Calle Secundaria #45, Zona Sur", color = Color.Gray)
            }
        }
    }
}

@Composable
fun ContactItem(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = Color(0xFF795548),
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(16.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall)
            Text(value, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun ApplicantFormScreen(navController: NavController, factory: ApplicantViewModelFactory) {

    // instancia del viewmodel y la base de datos
    val viewModel: ApplicantViewModel = viewModel(factory = factory)

    var nameInput by remember { mutableStateOf("") }
    var emailInput by remember { mutableStateOf("") }
    var phoneInput by remember { mutableStateOf("") }
    var addressInput by remember { mutableStateOf("") }
    var motivationInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Datos para Adopción",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // formulario

        OutlinedTextField(
            value = nameInput,
            onValueChange = { nameInput = it },
            label = { Text("Nombre Completo") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            label = { Text("Correo Electrónico") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = phoneInput,
            onValueChange = { phoneInput = it },
            label = { Text("Teléfono") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = addressInput,
            onValueChange = { addressInput = it },
            label = { Text("Dirección") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = motivationInput,
            onValueChange = { motivationInput = it },
            label = { Text("¿Por qué quieres adoptar?") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(bottom = 24.dp)
        )

        Button(
            onClick = {
                if (nameInput.isNotBlank() && motivationInput.isNotBlank()) {
                    val applicant = AdoptionApplicant(
                        name = nameInput,
                        email = emailInput,
                        phone = phoneInput,
                        address = addressInput,
                        motivation = motivationInput
                    )
                    viewModel.insertApplicant(applicant)

                    navController.navigate(Screen.ApplicantList.route)
                }
            },
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Text("Guardar Solicitud")
        }
    }
}

@Composable
fun ApplicantListScreen(navController: NavController, factory: ApplicantViewModelFactory) {

    val viewModel: ApplicantViewModel = viewModel(factory = factory)
    val applicants by viewModel.allApplicants.collectAsState(initial = emptyList())

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        // boton para agregar nuevo
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.ApplicantForm.route) }) {
                Icon(Icons.Filled.Add, contentDescription = "Agregar Solicitud")
            }
        }
    ) { paddingValues ->

        if (applicants.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
                Text("No hay solicitudes de adopción guardadas.", color = Color.Gray)
            }
        } else {
            // Lista de Solicitudes
            LazyColumn(modifier = Modifier.padding(paddingValues).padding(horizontal = 8.dp)) {
                items(applicants) { applicant ->
                    ApplicantListItem(applicant = applicant, navController = navController)
                }
            }
        }
    }
}

@Composable
fun ApplicantListItem(applicant: AdoptionApplicant, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable {
                applicant.applicantId?.let {
                    navController.navigate(Screen.ApplicantDetail.createRoute(it))
                }
            },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    applicant.name,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    "Email: ${applicant.email}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
            Icon(Icons.Filled.ArrowForwardIos, contentDescription = "Ver detalles")
        }
    }
}

@Composable
fun ApplicantDetailScreen(
    navController: NavController,
    factory: ApplicantViewModelFactory,
    applicantId: Int
) {
    val viewModel: ApplicantViewModel = viewModel(factory = factory)

    val applicantFlow = viewModel.getApplicant(applicantId)
    val applicant by applicantFlow.collectAsState(initial = null)

    var nameInput by remember(applicant) { mutableStateOf(applicant?.name ?: "") }
    var emailInput by remember(applicant) { mutableStateOf(applicant?.email ?: "") }
    var phoneInput by remember(applicant) { mutableStateOf(applicant?.phone ?: "") }
    var addressInput by remember(applicant) { mutableStateOf(applicant?.address ?: "") }
    var motivationInput by remember(applicant) { mutableStateOf(applicant?.motivation ?: "") }

    if (applicant == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Solicitud #$applicantId - Edición",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = nameInput,
            onValueChange = { nameInput = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            label = { Text("Correo") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = phoneInput,
            onValueChange = { phoneInput = it },
            label = { Text("Teléfono") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = addressInput,
            onValueChange = { addressInput = it },
            label = { Text("Dirección") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = motivationInput,
            onValueChange = { motivationInput = it },
            label = { Text("Motivación para adoptar") },
            modifier = Modifier.fillMaxWidth().height(120.dp).padding(bottom = 24.dp)
        )

        applicant?.let { currentApplicant ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // modificar/guardar los datos
                Button(
                    onClick = {
                        val updatedApplicant =
                            currentApplicant.copy( // se crea una copia con los datos nuevos
                                name = nameInput,
                                email = emailInput,
                                phone = phoneInput,
                                address = addressInput,
                                motivation = motivationInput
                            )
                        // actualiza el registro
                        viewModel.updateApplicant(updatedApplicant)
                        navController.popBackStack()
                    },
                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                ) {
                    Icon(Icons.Filled.Save, contentDescription = "Guardar")
                    Spacer(Modifier.width(4.dp))
                    Text("Modificar")
                }

                Button(
                    onClick = {
                        //eliminar el regustro actual
                        viewModel.deleteApplicant(currentApplicant)
                        navController.popBackStack() //regresa a la lista despues de eliminar
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.weight(1f).padding(start = 8.dp)
                ) {
                    Icon(Icons.Filled.Delete, contentDescription = "Eliminar")
                    Spacer(Modifier.width(4.dp))
                    Text("Eliminar")
                }
            }
        }
    }
}