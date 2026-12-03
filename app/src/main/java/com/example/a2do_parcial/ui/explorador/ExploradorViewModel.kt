package com.example.a2do_parcial.ui.explorador

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2do_parcial.data.repository.ExploradorRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExploradorViewModel(
    private val repository: ExploradorRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<ExploradorUiState> = MutableStateFlow(ExploradorUiState())
    val uiState: StateFlow<ExploradorUiState> = _uiState.asStateFlow()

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

            val publicaciones = try {
                repository.obtenerPublicaciones()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errores.add("No se pudieron cargar las publicaciones.")
                anterior.publicaciones
            }

            _uiState.value = ExploradorUiState(
                productos = productos,
                publicaciones = publicaciones,
                error = errores.joinToString(" ").ifEmpty { null },
            )
        }
    }
}
