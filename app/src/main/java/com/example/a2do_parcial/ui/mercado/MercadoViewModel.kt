package com.example.a2do_parcial.ui.mercado

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2do_parcial.data.repository.MercadoRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MercadoViewModel(
    private val repository: MercadoRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<MercadoUiState> = MutableStateFlow(MercadoUiState())
    val uiState: StateFlow<MercadoUiState> = _uiState.asStateFlow()

    init {
        cargarDatos()
    }

    fun cargarDatos() {
        viewModelScope.launch {
            val anterior = _uiState.value
            if (anterior.cargando) return@launch
            _uiState.value = anterior.copy(cargando = true, error = null)

            val errores = mutableListOf<String>()
            val productos = try {
                repository.obtenerProductos()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errores.add("No se pudieron cargar los productos.")
                anterior.productos
            }

            val tiposCambio = try {
                repository.obtenerTiposCambio()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errores.add("No se pudieron cargar los tipos de cambio.")
                anterior.tiposCambio
            }

            _uiState.value = MercadoUiState(
                productos = productos,
                tiposCambio = tiposCambio,
                error = errores.joinToString(" ").ifEmpty { null },
            )
        }
    }
}
