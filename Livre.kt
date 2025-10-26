package com.example.biblio1

data class Livre(
    val titre: String,
    val prix: Double,
    val imageUrl: String,
    val disponible: Boolean = true
)
