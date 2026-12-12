package com.example.videojuegosapp.ui
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.videojuegosapp.ui.screens.InicioScreen
import com.example.videojuegosapp.ui.screens.ResumenScreen

private object VideojuegosApp {
    const val Inicio = "inicio"
    const val Resumen = "resumen"
}
@Composable
fun VideojuegosApp() {
    val videojuegosController = rememberNavController()
    val videojuegosViewModel: VideojuegosViewmodel = viewModel()
    val uiState by videojuegosViewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(modifier = Modifier.padding()) { innerPadding ->
        NavHost(
            navController = videojuegosController,
            startDestination = VideojuegosApp.Inicio,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(VideojuegosApp.Inicio) {
                InicioScreen(
                    partidasCompletadas = uiState.partidasCompletadas,
                    onCompletarPartida = { videojuegosViewModel.completarPartidas() },
                    onReiniciar = { videojuegosViewModel.reiniciarPartidas() },
                    onResumen = { videojuegosController.navigate(VideojuegosApp.Resumen) }
                )
            }
            composable(VideojuegosApp.Resumen) {
                ResumenScreen(
                    partidasCompletadas = uiState.partidasCompletadas,
                    onVolver = { videojuegosController.popBackStack() }
                )
            }
        }
    }
}