package ni.edu.uam.inventarioacademico.viewmodel

import androidx.lifecycle.*
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import ni.edu.uam.inventarioacademico.data.Equipo
import ni.edu.uam.inventarioacademico.data.InventarioRepository

@OptIn(ExperimentalCoroutinesApi::class)
class EquipoViewModel(private val repository: InventarioRepository) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedCategoria = MutableStateFlow<String?>(null)
    val selectedCategoria = _selectedCategoria.asStateFlow()

    val equipos: StateFlow<List<Equipo>> = combine(_searchQuery, _selectedCategoria) { query, categoria ->
        Pair(query, categoria)
    }.flatMapLatest { (query, categoria) ->
        if (query.isNotEmpty()) {
            repository.buscarEquipos(query)
        } else if (categoria != null) {
            repository.filtrarPorCategoria(categoria)
        } else {
            repository.getEquipos()
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategoriaChange(categoria: String?) {
        _selectedCategoria.value = categoria
    }

    fun insertarEquipo(equipo: Equipo) {
        viewModelScope.launch {
            repository.insertarEquipo(equipo)
        }
    }

    fun actualizarEquipo(equipo: Equipo) {
        viewModelScope.launch {
            repository.actualizarEquipo(equipo)
        }
    }

    fun eliminarEquipo(equipo: Equipo) {
        viewModelScope.launch {
            repository.eliminarEquipo(equipo)
        }
    }

    suspend fun getEquipoById(id: Int): Equipo? {
        return repository.getEquipoById(id)
    }
}

class EquipoViewModelFactory(private val repository: InventarioRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EquipoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return EquipoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
