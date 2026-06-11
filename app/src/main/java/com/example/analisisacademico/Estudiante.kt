package com.example.analisisacademico

data class Estudiante(
    val nombre: String,
    val calificacion: Double? = null,
    val asistencia: Double? = null,
    val asesor: String? = null
)