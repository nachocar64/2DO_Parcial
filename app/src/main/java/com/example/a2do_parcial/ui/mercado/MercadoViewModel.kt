package com.example.a2do_parcial.ui.mercado

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2do_parcial.data.repository.MercadoRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MercadoViewModel(
    private val repository: MercadoRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<MercadoUiState> = MutableStateFlow(MercadoUiState())
    val uiState: StateFlow<MercadoUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observarProductos().collect { productos ->
                _uiState.update { it.copy(productos = productos) }
            }
        }
        viewModelScope.launch {
            repository.observarTiposCambio().collect { tiposCambio ->
                _uiState.update { it.copy(tiposCambio = tiposCambio) }
            }
        }
        cargarDatos()
    }

    fun cargarDatos() {
        viewModelScope.launch {
            if (_uiState.value.cargando) return@launch
            _uiState.update { it.copy(cargando = true, error = null) }

            try {
                repository.actualizarCache()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "No se pudieron actualizar los datos.") }
            } finally {
                _uiState.update { it.copy(cargando = false) }
            }
        }
    }
}
