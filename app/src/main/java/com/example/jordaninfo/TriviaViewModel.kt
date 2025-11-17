package com.example.jordaninfo

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.jordaninfo.data.QuestionsRepository
import com.example.jordaninfo.model.Pregunta

// Estado de la UI de la trivia
data class TriviaUiState(
    val preguntas: List<Pregunta> = emptyList(),
    val indice: Int = 0,
    val opcionSeleccionada: String? = null,
    val mostrarResultado: Boolean = false,
    val preguntasRespondidas: Int = 0,
    val preguntasCorrectas: Int = 0
)

// ViewModel para manejar la lógica de la trivia
class TriviaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        TriviaUiState(preguntas = QuestionsRepository.loadPreguntas())
    )

    val uiState: StateFlow<TriviaUiState> = _uiState.asStateFlow()

    fun selectOption(opcion: String) {
        _uiState.value = _uiState.value.copy(opcionSeleccionada = opcion)
    }

    fun enviarRespuesta() {
        val state = _uiState.value
        val pregunta = state.preguntas.getOrNull(state.indice) ?: return
        val esCorrecto = state.opcionSeleccionada == pregunta.respuestaCorrecta

        _uiState.value = state.copy(
            mostrarResultado = true,
            preguntasRespondidas = state.preguntasRespondidas + 1,
            preguntasCorrectas = state.preguntasCorrectas + if (esCorrecto) 1 else 0
        )
    }

    fun siguienteOReiniciar() {
        val state = _uiState.value
        if (state.indice < state.preguntas.size - 1) {
            // Siguiente pregunta
            _uiState.value = state.copy(
                indice = state.indice + 1,
                opcionSeleccionada = null,
                mostrarResultado = false
            )
        } else {
            // Reiniciar desde el inicio
            _uiState.value = state.copy(
                indice = 0,
                opcionSeleccionada = null,
                mostrarResultado = false,
                preguntasRespondidas = 0,
                preguntasCorrectas = 0
            )
        }
    }
}

