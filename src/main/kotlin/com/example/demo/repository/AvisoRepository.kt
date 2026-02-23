package com.example.demo.repository

import com.example.demo.model.Aviso
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AvisoRepository: JpaRepository<Aviso, Int> {


    fun findByComunidad_IdAndCategoria_Id(comunidadId: Int, categoriaId: Int): List<Aviso>

    fun findByComunidadId(comunidadId: Int): List<Aviso>


    fun findByComunidadIdAndEstado(comunidadId: Int, estado: String): List<Aviso>

}