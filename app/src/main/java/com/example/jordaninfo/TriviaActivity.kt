package com.example.jordaninfo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jordaninfo.ui.theme.JordanInfoTheme

data class Pregunta(
    val texto: String,
    val opciones: List<String>,
    val respuestaCorrecta: String
)

class TriviaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JordanInfoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TriviaScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TriviaScreen(modifier: Modifier = Modifier) {
    // Colores Jordan
    val rojoJordan = MaterialTheme.colorScheme.error // rojo fuerte
    val negroJordan = MaterialTheme.colorScheme.onSurfaceVariant // gris oscuro o negro
    val blancoJordan = MaterialTheme.colorScheme.background // blanco

    val preguntas = listOf(
        Pregunta(
            "¿En qué año se lanzó la primera zapatilla Air Jordan?",
            listOf("1982", "1985", "1990", "1995"),
            "1985"
        ),
        Pregunta(
            "¿Quién diseñó las primeras Air Jordan?",
            listOf("Tinker Hatfield", "Nike Team", "Michael Jordan", "Phil Knight"),
            "Tinker Hatfield"
        ),
        Pregunta(
            "¿Cuál fue la primera Air Jordan lanzada?",
            listOf("Air Jordan 1", "Air Jordan 3", "Air Jordan 5", "Air Jordan 11"),
            "Air Jordan 1"
        ),
        Pregunta(
            "¿En qué deporte se popularizó Michael Jordan?",
            listOf("Baloncesto", "Fútbol", "Tenis", "Golf"),
            "Baloncesto"
        ),
        Pregunta(
            "¿Qué color es icónico en las Air Jordan 1?",
            listOf("Rojo y negro", "Azul y blanco", "Verde y amarillo", "Negro y gris"),
            "Rojo y negro"
        ),

        // Preguntas nuevas añadidas

        Pregunta(
            "¿En qué año se lanzó la primera zapatilla Air Jordan (Jordan 1)?",
            listOf("1983", "1984", "1985", "1986"),
            "1985"
        ),
        Pregunta(
            "¿Qué diseñador estuvo a cargo de la creación de las Jordan 1?",
            listOf("Peter Moore", "Tinker Hatfield", "Bruce Kilgore", "Wilson Smith"),
            "Peter Moore"
        ),
        Pregunta(
            "¿Por qué las primeras Air Jordan 1 fueron polémicas en la NBA?",
            listOf(
                "Tenían un diseño demasiado llamativo",
                "No cumplían con las reglas de uniformidad de la NBA",
                "Eran demasiado caras",
                "Eran demasiado pesadas para el juego"
            ),
            "No cumplían con las reglas de uniformidad de la NBA"
        ),
        Pregunta(
            "¿Qué característica distintiva tiene la suela de las Air Jordan 3?",
            listOf("Tecnología Zoom Air", "Elephant print", "Suela translúcida", "Detalles en charol"),
            "Elephant print"
        ),
        Pregunta(
            "¿Cuál fue la primera zapatilla de la línea Jordan en incorporar el logo 'Jumpman'?",
            listOf("Jordan 1", "Jordan 2", "Jordan 3", "Jordan 4"),
            "Jordan 3"
        ),
        Pregunta(
            "¿Qué elemento de diseño inspiró a las Jordan 5?",
            listOf("Autos deportivos", "Aviones de combate", "Equipos de fútbol americano", "Elementos de la naturaleza"),
            "Aviones de combate"
        ),
        Pregunta(
            "¿Qué innovación se incluyó por primera vez en las Jordan 6?",
            listOf("Suela de goma translúcida", "Correa cruzada sobre el tobillo", "Tecnología de amortiguación Zoom Air", "Detalles reflectantes"),
            "Correa cruzada sobre el tobillo"
        ),
        Pregunta(
            "¿En qué evento deportivo se usaron las Jordan 7 por primera vez?",
            listOf("Juegos Olímpicos de Barcelona 1992", "Finales de la NBA 1991", "Juegos Olímpicos de Los Ángeles 1984", "Finales de la NBA 1993"),
            "Juegos Olímpicos de Barcelona 1992"
        ),
        Pregunta(
            "¿Qué característica distingue a las Jordan 8?",
            listOf("Suela de goma translúcida", "Cross-strap sobre el tobillo", "Estampado de leopardo", "Material de charol en la parte superior"),
            "Cross-strap sobre el tobillo"
        ),
        Pregunta(
            "¿Cuál fue el principal cambio en el diseño de las Jordan 9?",
            listOf("Suela con tracción mejorada", "Inclusión de detalles reflectantes", "Primera zapatilla sin el logo de Nike", "Suela de goma translúcida"),
            "Suela con tracción mejorada"
        ),
        Pregunta(
            "¿Qué elemento de diseño distingue a las Jordan 10?",
            listOf("Suela con lista de logros de Jordan", "Detalles de elefante en la parte superior", "Material de charol en los laterales", "Diseño inspirado en el baloncesto europeo"),
            "Suela con lista de logros de Jordan"
        ),
        Pregunta(
            "¿Qué tecnología innovadora incluyeron las Jordan 11?",
            listOf("Zoom Air", "Air-Sole visible en el talón", "Suela de goma translúcida", "Suela de tracción doble"),
            "Suela de goma translúcida"
        ),
        Pregunta(
            "¿Qué marca de calzado lanzó las primeras Jordan 12?",
            listOf("Puma", "Nike", "Adidas", "Reebok"),
            "Nike"
        ),
        Pregunta(
            "¿En qué año fueron lanzadas las Air Jordan 12?",
            listOf("1994", "1995", "1996", "1997"),
            "1997"
        ),
        Pregunta(
            "¿Cuál fue el principal tema de diseño detrás de las Jordan 12?",
            listOf("Elementos de la cultura japonesa", "La arquitectura europea", "Autos de lujo", "El mundo del cine"),
            "Elementos de la cultura japonesa"
        ),
        Pregunta(
            "¿Qué evento importante en la carrera de Michael Jordan se asoció con el lanzamiento de las Jordan 6?",
            listOf("Su primer MVP de la NBA", "Su primer retiro del baloncesto", "Su primer campeonato de la NBA", "Su debut en la NBA"),
            "Su primer campeonato de la NBA"
        )
    )

    var indicePregunta by remember { mutableStateOf(0) }
    var opcionSeleccionada by remember { mutableStateOf<String?>(null) }
    var mostrarResultado by remember { mutableStateOf(false) }
    var esCorrecto by remember { mutableStateOf(false) }
    var preguntasRespondidas by remember { mutableStateOf(0) }
    var preguntasCorrectas by remember { mutableStateOf(0) }

    val preguntaActual = preguntas[indicePregunta]

    Surface(
        modifier = modifier.fillMaxSize(),
        color = negroJordan
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Pregunta ${indicePregunta + 1} de ${preguntas.size}",
                style = MaterialTheme.typography.titleMedium,
                color = blancoJordan
            )

            Text(
                text = preguntaActual.texto,
                style = MaterialTheme.typography.headlineSmall,
                color = blancoJordan
            )

            preguntaActual.opciones.forEach { opcion ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (opcion == opcionSeleccionada) rojoJordan else MaterialTheme.colorScheme.surfaceVariant
                    ),
                    onClick = {
                        if (!mostrarResultado) {
                            opcionSeleccionada = opcion
                        }
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = opcionSeleccionada == opcion,
                            onClick = {
                                if (!mostrarResultado) {
                                    opcionSeleccionada = opcion
                                }
                            },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = rojoJordan,
                                unselectedColor = blancoJordan
                            )
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = opcion,
                            color = if (opcion == opcionSeleccionada) blancoJordan else MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            Button(
                onClick = {
                    opcionSeleccionada?.let { respuesta ->
                        esCorrecto = respuesta == preguntaActual.respuestaCorrecta
                        mostrarResultado = true
                        preguntasRespondidas++
                        if (esCorrecto) preguntasCorrectas++
                    }
                },
                enabled = opcionSeleccionada != null && !mostrarResultado,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = rojoJordan)
            ) {
                Text(text = "Enviar respuesta", color = blancoJordan)
            }

            if (mostrarResultado) {
                Text(
                    text = if (esCorrecto) "¡Correcto! 🎉" else "Incorrecto. La respuesta correcta es: ${preguntaActual.respuestaCorrecta}",
                    color = if (esCorrecto) rojoJordan else MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (indicePregunta < preguntas.size - 1) {
                            indicePregunta++
                            opcionSeleccionada = null
                            mostrarResultado = false
                        } else {
                            /// Reiniciar trivia al final
                            indicePregunta = 0
                            opcionSeleccionada = null
                            mostrarResultado = false
                            preguntasRespondidas = 0
                            preguntasCorrectas = 0
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = rojoJordan)
                ) {
                    Text(
                        text = if (indicePregunta < preguntas.size - 1) "Siguiente pregunta" else "Reiniciar trivia",
                        color = blancoJordan
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            if (preguntasRespondidas > 0) {
                Text(
                    text = "Preguntas respondidas: $preguntasRespondidas\nCorrectas: $preguntasCorrectas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = blancoJordan
                )
            }
        }
    }
}
