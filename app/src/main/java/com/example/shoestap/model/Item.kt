package com.example.shoestap.model

import java.io.Serializable

// Serializable permite que el zapato viaje completo a la pantalla de detalles
data class Item(
    val nombre: String,
    val urlImagen: String,
    val precio: Double
) : Serializable
