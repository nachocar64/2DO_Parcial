package com.example.a2do_parcial.ui.mercado

import androidx.lifecycle.ViewModel
import com.example.a2do_parcial.data.repository.MercadoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MercadoViewModel(
    private val repository: MercadoRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<MercadoUiState> = MutableStateFlow(MercadoUiState())
    val uiState: StateFlow<MercadoUiState> = _uiState.asStateFlow()

    fun cargarDatos(): Unit = TODO("Cargar datos desde MercadoRepository")
}
