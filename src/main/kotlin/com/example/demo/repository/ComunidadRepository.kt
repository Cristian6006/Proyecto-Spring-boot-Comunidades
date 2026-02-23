package com.example.demo.repository

import com.example.demo.model.Comunidad
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ComunidadRepository: JpaRepository<Comunidad, Int>