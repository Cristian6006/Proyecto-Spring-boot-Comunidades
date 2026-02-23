package com.example.demo.model

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.time.LocalDateTime

@Entity
@Table(name = "usuario")
data class Usuario(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,
    @Column(nullable = false)
    val nombre: String? = null,
    @Column(nullable = false, unique = true)
    val email: String? = null,
    @Column(name = "password_hash", nullable = false)
    val password: String? = null,
    @Column(nullable = false)
    val direccion: String? = null,
    val telefono: String? = null,
    @CreationTimestamp
    @Column(name = "fecha_registro", updatable = false)
    val fechaRegistro: LocalDateTime? = null,
    @ManyToOne
    @JoinColumn(name = "comunidad_id", nullable = false)
    val comunidad: Comunidad? = null
)
