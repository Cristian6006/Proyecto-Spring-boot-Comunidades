package com.example.demo.model

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import java.time.LocalDateTime

@Entity
@Table(name = "aviso")
data class Aviso(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,
    @Column(nullable = false)
    val titulo: String? = null,
    @Column(columnDefinition = "TEXT")
    val descripcion: String? = null,
    var estado: String = "PENDIENTE",
    @CreationTimestamp
    @Column(name = "fecha_publicacion", updatable = false)
    val fechaPublicacion: LocalDateTime? = null,
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    val usuario: Usuario? = null,
    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    val categoria: Categoria? = null,
    @ManyToOne
    @JoinColumn(name = "comunidad_id", nullable = false)
    val comunidad: Comunidad? = null
)
