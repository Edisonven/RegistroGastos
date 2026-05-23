package com.example.registrogastos.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import com.example.registrogastos.ViweModels.ExpenseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpensesFormScreen(navController: NavController,expenseViewModel: ExpenseViewModel) {

    var medidor by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }

    val opciones = listOf("Agua", "Luz", "Gas")
    var opcionSeleccionada by remember { mutableStateOf("Agua") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro Medidor") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
        ) {

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(40.dp))

                OutlinedTextField(
                    value = medidor,
                    onValueChange = { medidor = it },
                    label = { Text("Medidor") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = fecha,
                    onValueChange = { fecha = it },
                    label = { Text("Fecha") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(40.dp))

                Column(modifier = Modifier.fillMaxWidth()) {

                    Text(text = "Medidor de:")

                    Spacer(modifier = Modifier.height(16.dp))

                    opciones.forEach { opcion ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (opcion == opcionSeleccionada),
                                    onClick = { opcionSeleccionada = opcion },
                                    role = Role.RadioButton
                                )
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            RadioButton(
                                selected = (opcion == opcionSeleccionada),
                                onClick = { opcionSeleccionada = opcion }
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(text = opcion)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(50.dp))

                Button(
                    onClick = {
                        expenseViewModel.addExpense(
                            expenseType = opcionSeleccionada,
                            meterValue = medidor,
                            dateValue = fecha
                        )
                        medidor = ""
                        fecha = ""
                        opcionSeleccionada = "Agua"
                    },
                    modifier = Modifier
                        .width(220.dp)
                        .height(55.dp),
                    shape = MaterialTheme.shapes.extraLarge
                ) {
                    Text(text = "Registrar medición", fontSize = 16.sp)
                }
            }
        }
    }
}