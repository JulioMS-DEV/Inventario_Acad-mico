package ni.edu.uam.inventarioacademico.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ni.edu.uam.inventarioacademico.viewmodel.PrestamoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrestamoFormScreen(
    viewModel: PrestamoViewModel,
    onBack: () -> Unit
) {
    val equiposDisponibles by viewModel.equiposDisponibles.collectAsStateWithLifecycle()
    
    var selectedEquipoId by remember { mutableStateOf<Int?>(null) }
    var solicitante by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrar Préstamo") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                val selectedEquipo = equiposDisponibles.find { it.id == selectedEquipoId }
                OutlinedTextField(
                    value = selectedEquipo?.nombre ?: "Seleccionar Equipo",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Equipo Disponible") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    if (equiposDisponibles.isEmpty()) {
                        DropdownMenuItem(
                            text = { Text("No hay equipos disponibles") },
                            onClick = { expanded = false }
                        )
                    } else {
                        equiposDisponibles.forEach { equipo ->
                            DropdownMenuItem(
                                text = { Text("${equipo.nombre} (${equipo.numeroSerie})") },
                                onClick = {
                                    selectedEquipoId = equipo.id
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }

            OutlinedTextField(
                value = solicitante,
                onValueChange = { solicitante = it },
                label = { Text("Nombre del Solicitante") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    selectedEquipoId?.let {
                        viewModel.registrarPrestamo(it, solicitante)
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedEquipoId != null && solicitante.isNotBlank()
            ) {
                Text("Confirmar Préstamo")
            }
        }
    }
}
