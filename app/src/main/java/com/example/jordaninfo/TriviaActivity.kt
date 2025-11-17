package com.example.jordaninfo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.jordaninfo.ui.theme.JordanInfoTheme

class TriviaActivity : ComponentActivity() {
    private val viewModel: TriviaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JordanInfoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TriviaScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun TriviaScreen(modifier: Modifier = Modifier, viewModel: TriviaViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Colores Jordan
    val rojoJordan = Color(0xFFE10600)
    val negroJordan = Color(0xFF121212)
    val grisSuave = Color(0xFFE0E0E0)

    val preguntaActual = state.preguntas.getOrNull(state.indice)

    // Fondo degradado rojo-negro
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(rojoJordan.copy(alpha = 0.8f), negroJordan)
                )
            )
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Encabezado
            Text(
                text = "Trivia Jordan",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold
                ),
                modifier = Modifier.padding(top = 8.dp)
            )

            Text(
                text = "Pregunta ${state.indice + 1} de ${state.preguntas.size}",
                color = grisSuave,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )

            if (preguntaActual != null) {
                // Pregunta principal
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1C))
                ) {
                    Text(
                        text = preguntaActual.texto,
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(20.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Opciones con animación de color
                preguntaActual.opciones.forEach { opcion ->
                    val baseColor = when {
                        state.mostrarResultado && opcion == preguntaActual.respuestaCorrecta -> Color(0xFF2E7D32)
                        state.mostrarResultado && opcion == state.opcionSeleccionada -> Color(0xFFC62828)
                        opcion == state.opcionSeleccionada -> rojoJordan.copy(alpha = 0.8f)
                        else -> Color(0xFF2A2A2A)
                    }

                    val animatedColor by animateColorAsState(
                        targetValue = baseColor,
                        animationSpec = tween(durationMillis = 300),
                        label = "opcion_color"
                    )

                    Card(
                        onClick = {
                            if (!state.mostrarResultado) viewModel.selectOption(opcion)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = animatedColor)
                    ) {
                        Text(
                            text = opcion,
                            color = Color.White,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Botón de enviar
                Button(
                    onClick = { viewModel.enviarRespuesta() },
                    enabled = state.opcionSeleccionada != null && !state.mostrarResultado,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = rojoJordan)
                ) {
                    Text("Enviar respuesta", color = Color.White, fontWeight = FontWeight.Bold)
                }

                // Resultado y botón siguiente
                if (state.mostrarResultado) {
                    val esCorrecto = state.opcionSeleccionada == preguntaActual.respuestaCorrecta

                    Text(
                        text = if (esCorrecto) "¡Correcto! 🎉" else "Incorrecto ❌\nLa respuesta era: ${preguntaActual.respuestaCorrecta}",
                        color = if (esCorrecto) Color(0xFF81C784) else Color(0xFFEF9A9A),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(top = 12.dp)
                    )

                    Button(
                        onClick = { viewModel.siguienteOReiniciar() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
                    ) {
                        Text(
                            text = if (state.indice < state.preguntas.size - 1) "Siguiente pregunta" else "Reiniciar trivia",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Puntaje
                if (state.preguntasRespondidas > 0) {
                    Text(
                        text = "Progreso: ${state.preguntasRespondidas} / ${state.preguntas.size}\nCorrectas: ${state.preguntasCorrectas}",
                        color = Color.LightGray,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
