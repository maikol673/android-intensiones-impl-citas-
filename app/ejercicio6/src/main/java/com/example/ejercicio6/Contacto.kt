package com.example.ejercicio6

import java.io.Serializable

data class Contacto(
    val id: Int,
    val nombre: String,
    val telefono: String
) : Serializable