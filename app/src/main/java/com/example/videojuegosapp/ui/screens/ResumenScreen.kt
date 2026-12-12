package com.example.videojuegosapp.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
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
fun ResumenScreen(modifier: Modifier = Modifier, partidasCompletadas: Int, onVolver: () -> Unit) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.resumen), style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = modifier.height(16.dp))
        Text("${stringResource(R.string.partidas_completadas)} $partidasCompletadas",
            fontSize = 30.sp)
        Spacer(modifier = modifier.height(16.dp))
        val jugador = when {
            partidasCompletadas in 0..2 -> stringResource(R.string.principiante)
            partidasCompletadas in 3..5 -> stringResource(R.string.intermedio)
            else -> stringResource(R.string.experto)
        }
        Text("${stringResource(R.string.nivel)} $jugador", fontSize = 24.sp)
        Spacer(modifier = modifier.height(16.dp))
        Button(onClick = onVolver) {
            Text(text = "Volver")
        }
    }
}
@Preview(name = "ResumenScreen", showBackground = true)
@Composable
private fun ResumenScreenPreview() {
    VideojuegosAppTheme {
        ResumenScreen(partidasCompletadas = 0, onVolver = {})
    }
}