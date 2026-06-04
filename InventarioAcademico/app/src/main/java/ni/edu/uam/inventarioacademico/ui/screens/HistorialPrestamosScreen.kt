package ni.edu.uam.inventarioacademico.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ni.edu.uam.inventarioacademico.data.EquipoConPrestamo
import ni.edu.uam.inventarioacademico.viewmodel.PrestamoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialPrestamosScreen(
    viewModel: PrestamoViewModel,
    onBack: () -> Unit
) {
    val historial by viewModel.historialPrestamos.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Historial de Préstamos") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(historial) { item ->
                HistorialItem(item)
            }
        }
    }
}

@Composable
fun HistorialItem(item: EquipoConPrestamo) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = item.equipo.nombre, style = MaterialTheme.typography.titleMedium)
                
                val isReturned = item.prestamo.fechaDevolucion != null
                val statusText = if (isReturned) "Devuelto" else "Activo"
                val statusColor = if (isReturned) Color(0xFF4CAF50) else Color(0xFFF44336)
                
                Surface(
                    color = statusColor.copy(alpha = 0.1f),
                    shape = MaterialTheme.shapes.extraSmall
                ) {
                    Text(
                        text = statusText,
                        color = statusColor,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }
            }
            Text(text = "Solicitante: ${item.prestamo.solicitante}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Préstamo: ${item.prestamo.fechaPrestamo}", style = MaterialTheme.typography.bodySmall)
            item.prestamo.fechaDevolucion?.let {
                Text(text = "Devolución: $it", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }
    }
}
