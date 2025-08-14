package com.example.becas.data

data class Postulacion(
    val nombre: String,
    val carrera: String,
    val tipoBeca: String,
    var estado: String = "Pendiente",
    val requisitos: MutableMap<String, Boolean>
)