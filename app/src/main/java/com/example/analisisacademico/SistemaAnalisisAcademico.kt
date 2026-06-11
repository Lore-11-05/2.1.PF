package com.example.analisisacademico

class SistemaAnalisisAcademico {

    private val estudiantes = mutableListOf<Estudiante>()

    init {
        estudiantes.addAll(
            listOf(
                Estudiante("Ana Martinez", 95.0, 98.0, "Dr. Gomez"),
                Estudiante("Carlos Lopez", 87.5, 85.0, "Dra. Rodriguez"),
                Estudiante("Maria Garcia", 72.0, 70.0, "Dr. Gomez"),
                Estudiante("Jose Fernandez", 45.0, 40.0, "Dra. Rodriguez"),
                Estudiante("Laura Sanchez", null, 95.0, "Dr. Perez"),
                Estudiante("Pedro Ramirez", 88.0, null, "Dra. Lopez"),
                Estudiante("Sofia Torres", 92.0, 90.0, null),
                Estudiante("Diego Castro", 35.0, 30.0, "Dr. Gomez"),
                Estudiante("Valentina Ortiz", 78.0, 82.0, "Dra. Rodriguez"),
                Estudiante("Mateo Ruiz", 65.0, 60.0, "Dr. Perez"),
                Estudiante("Isabella Mendoza", 55.0, 50.0, "Dra. Lopez"),
                Estudiante("Lucas Herrera", null, null, "Dr. Gomez"),
                Estudiante("Camila Vargas", 82.0, 88.0, "Dra. Rodriguez"),
                Estudiante("Nicolas Silva", 68.0, 72.0, null),
                Estudiante("Valeria Castro", 91.0, 94.0, "Dr. Perez")
            )
        )
    }

    fun clasificarDesempeno(calificacion: Double?): NivelDesempeno {
        return when {
            calificacion == null -> NivelDesempeno.SIN_CALIFICACION
            calificacion in 90.0..100.0 -> NivelDesempeno.EXCELENTE
            calificacion in 75.0..89.9 -> NivelDesempeno.BUENO
            calificacion in 60.0..74.9 -> NivelDesempeno.SUFICIENTE
            calificacion in 0.0..59.9 -> NivelDesempeno.INSUFICIENTE
            else -> NivelDesempeno.SIN_CALIFICACION
        }
    }

    fun estaEnRiesgo(estudiante: Estudiante): Boolean {
        val bajoRendimiento = estudiante.calificacion != null && estudiante.calificacion < 60.0
        val bajaAsistencia = estudiante.asistencia != null && estudiante.asistencia < 65.0
        val infoIncompleta = estudiante.calificacion == null ||
                estudiante.asistencia == null ||
                estudiante.asesor == null
        return bajoRendimiento || bajaAsistencia || infoIncompleta
    }

    fun mostrarReporteCompleto() {
        println("\n" + "=".repeat(80))
        println("REPORTE COMPLETO DE ESTUDIANTES")
        println("=".repeat(80))

        estudiantes.forEachIndexed { idx, est ->
            println("\nEstudiante ${idx + 1}: ${est.nombre}")
            println("   Calificacion: ${est.calificacion ?: "No registrada"}")
            println("   Asistencia: ${est.asistencia ?: "No registrada"}%")
            println("   Asesor: ${est.asesor ?: "No asignado"}")
            println("   Nivel: ${clasificarDesempeno(est.calificacion)}")
            println("   En riesgo: ${if (estaEnRiesgo(est)) "SI" else "NO"}")
        }
    }

    fun mostrarEstudiantesEnRiesgo() {
        val enRiesgo = estudiantes.filter { estaEnRiesgo(it) }
        println("\n" + "=".repeat(80))
        println("ESTUDIANTES EN RIESGO (${enRiesgo.size})")
        println("=".repeat(80))

        enRiesgo.forEach { est ->
            println("\n${est.nombre}")
            println("   Calificacion: ${est.calificacion ?: "No registrada"}")
            println("   Asistencia: ${est.asistencia ?: "No registrada"}%")
            println("   Asesor: ${est.asesor ?: "No asignado"}")
        }
    }

    fun agruparPorDesempeno() {
        println("\n" + "=".repeat(80))
        println("ESTUDIANTES POR NIVEL DE DESEMPENO")
        println("=".repeat(80))

        val grupos = estudiantes.groupBy { clasificarDesempeno(it.calificacion) }
        NivelDesempeno.values().forEach { nivel ->
            val lista = grupos[nivel] ?: emptyList()
            println("\n$nivel: ${lista.size} estudiantes")
            lista.forEach { println("   ${it.nombre}") }
        }
    }

    fun calcularIndicadores() {
        println("\n" + "=".repeat(80))
        println("INDICADORES GENERALES")
        println("=".repeat(80))

        val notasValidas = estudiantes.mapNotNull { it.calificacion }
        val promedio = if (notasValidas.isNotEmpty()) notasValidas.average() else 0.0
        println("\nPromedio general: ${String.format("%.2f", promedio)}")

        val porCategoria = estudiantes.groupingBy { clasificarDesempeno(it.calificacion) }.eachCount()
        println("\nCantidad por categoria:")
        porCategoria.forEach { (nivel, cantidad) -> println("   $nivel: $cantidad") }

        val totalRiesgo = estudiantes.count { estaEnRiesgo(it) }
        val porcentajeRiesgo = (totalRiesgo.toDouble() / estudiantes.size) * 100
        println("\nPorcentaje en riesgo: ${String.format("%.1f", porcentajeRiesgo)}%")

        println("\nRegistros incompletos:")
        println("   Sin calificacion: ${estudiantes.count { it.calificacion == null }}")
        println("   Sin asistencia: ${estudiantes.count { it.asistencia == null }}")
        println("   Sin asesor: ${estudiantes.count { it.asesor == null }}")
    }

    fun generarResumen() {
        println("\n" + "=".repeat(80))
        println("RESUMEN EJECUTIVO")
        println("=".repeat(80))

        val total = estudiantes.size
        val completos = estudiantes.count { it.calificacion != null && it.asistencia != null && it.asesor != null }
        val riesgo = estudiantes.count { estaEnRiesgo(it) }

        println("\nESTADO GENERAL:")
        println("   Total estudiantes: $total")
        println("   Informacion completa: $completos")
        println("   Tasa completitud: ${String.format("%.1f", (completos.toDouble() / total) * 100)}%")

        if (riesgo > total / 3) {
            println("\nACCION URGENTE: $riesgo estudiantes en riesgo")
        } else if (riesgo > 0) {
            println("\nSeguimiento especial a $riesgo estudiantes")
        } else {
            println("\nSin estudiantes en riesgo")
        }
    }

    fun ejecutarAnalisis() {
        mostrarReporteCompleto()
        mostrarEstudiantesEnRiesgo()
        agruparPorDesempeno()
        calcularIndicadores()
        generarResumen()
    }
}