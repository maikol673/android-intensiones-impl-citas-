package com.example.ejercicio7

import java.io.Serializable

data class Nota(
    val id: Int,
    val titulo: String,
    val contenido: String
) : Serializable