package com.example.jordaninfo.data

import com.example.jordaninfo.model.Pregunta

// Repositorio de preguntas de la trivia
object QuestionsRepository {

    fun loadPreguntas(): List<Pregunta> = listOf(
        Pregunta(
            "¿En qué año se lanzó la primera zapatilla Air Jordan?",
            listOf("1982", "1985", "1990", "1995"),
            "1985"
        ),
        Pregunta(
            "¿Quién diseñó las primeras Air Jordan?",
            listOf("Peter Moore", "Tinker Hatfield", "Bruce Kilgore", "Phil Knight"),
            "Peter Moore"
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
        )
    )
}

