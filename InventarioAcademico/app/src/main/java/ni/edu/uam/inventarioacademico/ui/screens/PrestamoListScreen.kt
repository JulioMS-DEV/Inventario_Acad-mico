package ni.edu.uam.inventarioacademico.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ni.edu.uam.inventarioacademico.data.EquipoConPrestamo
import ni.edu.uam.inventarioacademico.viewmodel.PrestamoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrestamoListScreen(
    viewModel: PrestamoViewModel,
    onNavigateToForm: () -> Unit,
    onBack: () -> Unit
) {
    val prestamos by viewModel.prestamosActivos.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Préstamos Activos") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToForm) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { padding ->
        if (prestamos.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No hay préstamos activos")
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(prestamos) { item ->
                    PrestamoItem(item) {
                        viewModel.registrarDevolucion(item.prestamo.id)
                    }
                }
            }
        }
    }
}

@Composable
fun PrestamoItem(item: EquipoConPrestamo, onReturn: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.equipo.nombre, style = MaterialTheme.typography.titleMedium)
                Text(text = "Solicitante: ${item.prestamo.solicitante}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Fecha: ${item.prestamo.fechaPrestamo}", style = MaterialTheme.typography.bodySmall)
            }
            Button(onClick = onReturn) {
                Icon(Icons.Default.CheckCircle, contentDescription = null)
                Spacer(Modifier.width(4.dp))
                Text("Devolver")
            }
        }
    }
}
