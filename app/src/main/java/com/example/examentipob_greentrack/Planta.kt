package com.example.examentipob_greentrack

import java.io.Serializable

data class Planta(
    val id:                 String,
    val nombre:             String,
    val ubicacion:          String,
    val notas:              String,
    val fechaUltimoRiego:   String,
    val horaUltimoRiego:    String,
    var estadoSalud:        EstadoSalud,
    val imagen:             ImagenesPlanta
) : Serializable
