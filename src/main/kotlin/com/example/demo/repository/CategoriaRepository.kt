package com.example.demo.repository

import com.example.demo.model.Categoria
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CategoriaRepository: JpaRepository<Categoria, Int> {
    fun findByNombre(nombre: String): Categoria?
}