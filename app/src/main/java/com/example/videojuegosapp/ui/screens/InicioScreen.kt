package com.example.videojuegosapp.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.videojuegosapp.R
import com.example.videojuegosapp.theme.VideojuegosAppTheme

@Composable
fun InicioScreen(modifier: Modifier = Modifier, partidasCompletadas: Int, onCompletarPartida: () -> Unit,
              onReiniciar: () -> Unit , onResumen: () -> Unit) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.control_de_videojuegos), fontSize = 30.sp)
        Spacer(modifier = modifier.height(16.dp))
        Text("${stringResource(R.string.partidas_completadas)} $partidasCompletadas",
            fontSize = 27.sp)
        Spacer(modifier = modifier.height(12.dp))
        Button(onCompletarPartida) {
            Text(text = stringResource(R.string.completar_partida), fontSize = 24.sp)
        }
        Spacer(modifier = modifier.height(8.dp))
        Button(onReiniciar) {
            Text(text = stringResource(R.string.reiniciar), fontSize = 24.sp)
        }
        Spacer(modifier = modifier.height(8.dp))
        Button(onResumen) {
            Text(text = stringResource(R.string.estadisticas), fontSize = 24.sp)
        }
    }
}

@Preview(name = "InicioScreen", showBackground = true)
@Composable
private fun InicioScreenPreview() {
    VideojuegosAppTheme {
        InicioScreen(partidasCompletadas = 0, onCompletarPartida= {},
        onReiniciar = {}, onResumen ={})
    }
}