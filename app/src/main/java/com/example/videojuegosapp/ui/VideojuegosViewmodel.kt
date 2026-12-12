package com.example.videojuegosapp.ui
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class VideojuegosViewmodel: ViewModel() {
    private val _uiState = MutableStateFlow(VideojuegosUiState())

    val uiState: StateFlow<VideojuegosUiState> = _uiState.asStateFlow()

    fun completarPartidas() {
        _uiState.update { it.copy(partidasCompletadas = it.partidasCompletadas + 1)
        }
    }

    fun reiniciarPartidas() {
        _uiState.update { it.copy(partidasCompletadas = 0) }
        }
    }