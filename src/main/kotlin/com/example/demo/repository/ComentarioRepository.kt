package com.example.demo.repository

import com.example.demo.model.Comentario
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ComentarioRepository: JpaRepository<Comentario, Int> {
    fun findByAvisoId(avisoId: Int): List<Comentario>
}