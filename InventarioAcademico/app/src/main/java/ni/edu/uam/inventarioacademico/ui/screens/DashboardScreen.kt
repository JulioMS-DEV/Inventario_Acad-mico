package ni.edu.uam.inventarioacademico.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ni.edu.uam.inventarioacademico.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onNavigateToEquipos: () -> Unit,
    onNavigateToPrestamos: () -> Unit,
    onNavigateToHistorial: () -> Unit
) {
    val total by viewModel.totalEquipos.collectAsStateWithLifecycle()
    val disponibles by viewModel.equiposDisponibles.collectAsStateWithLifecycle()
    val prestados by viewModel.equiposPrestados.collectAsStateWithLifecycle()
    val catPrincipal by viewModel.categoriaPrincipal.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Dashboard") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                item {
                    StatCard("Total Equipos", total.toString(), Icons.Default.Inventory, MaterialTheme.colorScheme.primaryContainer)
                }
                item {
                    StatCard("Disponibles", disponibles.toString(), Icons.Default.CheckCircle, MaterialTheme.colorScheme.tertiaryContainer)
                }
                item {
                    StatCard("Prestados", prestados.toString(), Icons.Default.Pending, MaterialTheme.colorScheme.errorContainer)
                }
                item {
                    StatCard("Categoría Top", catPrincipal ?: "N/A", Icons.Default.Category, MaterialTheme.colorScheme.secondaryContainer)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onNavigateToEquipos,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Icon(Icons.Default.Devices, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Gestión de Equipos")
                }
                Button(
                    onClick = onNavigateToPrestamos,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Icon(Icons.Default.Assignment, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Préstamos Activos")
                }
                Button(
                    onClick = onNavigateToHistorial,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Icon(Icons.Default.History, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Historial de Préstamos")
                }
            }
        }
    }
}

@Composable
fun StatCard(title: String, value: String, icon: ImageVector, containerColor: androidx.compose.ui.graphics.Color) {
    Card(
        colors = CardDefaults.cardColors(containerColor = containerColor),
        modifier = Modifier.height(120.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null)
            Text(text = title, style = MaterialTheme.typography.labelMedium)
            Text(text = value, style = MaterialTheme.typography.headlineSmall)
        }
    }
}
