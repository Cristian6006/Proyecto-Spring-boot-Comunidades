package com.example.demo.model

import jakarta.persistence.*

@Entity
@Table(name = "comunidad")
data class Comunidad(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,
    @Column(nullable = false, unique = true)
    val nombre: String? = null,
    @Column(nullable = false)
    val direccion: String? = null,
    val codigoAcceso: String? = null
)
