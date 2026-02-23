package com.example.demo.model

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.time.LocalDateTime

@Entity
@Table(name = "comentario")
data class Comentario(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,
    @Column(columnDefinition = "TEXT", nullable = false)
    val texto: String,
    @CreationTimestamp
    @Column(name = "fecha_comentario", updatable = false)
    val fechaComentario: LocalDateTime? = null,
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    val usuario: Usuario,
    @ManyToOne
    @JoinColumn(name = "aviso_id", nullable = false)
    val aviso: Aviso
)
