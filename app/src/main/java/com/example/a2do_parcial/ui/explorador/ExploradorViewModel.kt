package com.example.a2do_parcial.ui.explorador

import androidx.lifecycle.ViewModel
import com.example.a2do_parcial.data.repository.ExploradorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ExploradorViewModel(
    private val repository: ExploradorRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<ExploradorUiState> = MutableStateFlow(ExploradorUiState())
    val uiState: StateFlow<ExploradorUiState> = _uiState.asStateFlow()

    fun cargarDatos(): Unit = TODO("Cargar datos desde ExploradorRepository")
}
