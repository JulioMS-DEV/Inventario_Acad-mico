package ni.edu.uam.inventarioacademico.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ni.edu.uam.inventarioacademico.data.Equipo
import ni.edu.uam.inventarioacademico.viewmodel.EquipoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EquipoFormScreen(
    viewModel: EquipoViewModel,
    equipoId: Int? = null,
    onBack: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("Laptops") }
    var marca by remember { mutableStateOf("") }
    var numeroSerie by remember { mutableStateOf("") }
    
    val isEdit = equipoId != null
    
    LaunchedEffect(equipoId) {
        if (equipoId != null) {
            val equipo = viewModel.getEquipoById(equipoId)
            if (equipo != null) {
                nombre = equipo.nombre
                categoria = equipo.categoria
                marca = equipo.marca
                numeroSerie = equipo.numeroSerie
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEdit) "Editar Equipo" else "Nuevo Equipo") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del Equipo") },
                modifier = Modifier.fillMaxWidth()
            )
            
            // Simplified Category Selection
            val categorias = listOf("Laptops", "Monitores", "Proyectores", "Periféricos", "Otros")
            var expanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = categoria,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Categoría") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    categorias.forEach { selectionOption ->
                        DropdownMenuItem(
                            text = { Text(selectionOption) },
                            onClick = {
                                categoria = selectionOption
                                expanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = marca,
                onValueChange = { marca = it },
                label = { Text("Marca") },
                modifier = Modifier.fillMaxWidth()
            )
            
            OutlinedTextField(
                value = numeroSerie,
                onValueChange = { numeroSerie = it },
                label = { Text("Número de Serie") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = {
                    if (nombre.isNotBlank() && numeroSerie.isNotBlank()) {
                        val equipo = Equipo(
                            id = equipoId ?: 0,
                            nombre = nombre,
                            categoria = categoria,
                            marca = marca,
                            numeroSerie = numeroSerie,
                            disponible = true // For now keep it simple
                        )
                        if (isEdit) viewModel.actualizarEquipo(equipo) else viewModel.insertarEquipo(equipo)
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = nombre.isNotBlank() && numeroSerie.isNotBlank()
            ) {
                Text(if (isEdit) "Actualizar" else "Guardar")
            }
        }
    }
}
