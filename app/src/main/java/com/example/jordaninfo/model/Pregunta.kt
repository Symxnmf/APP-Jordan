package com.example.jordaninfo.model

// Modelo de datos para las preguntas de la trivia
data class Pregunta(
    val texto: String,
    val opciones: List<String>,
    val respuestaCorrecta: String
)

