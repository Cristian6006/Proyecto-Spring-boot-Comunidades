package com.example.demo.controller

import com.example.demo.model.Comunidad
import com.example.demo.repository.ComunidadRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/comunidades")
class ComunidadController {

    @Autowired
    lateinit var comunidadRepository: ComunidadRepository

    @PostMapping
    fun crear(@RequestBody comunidad: Comunidad): Comunidad {
        return comunidadRepository.save(comunidad)
    }

    @GetMapping
    fun listar(): List<Comunidad> {
        return comunidadRepository.findAll()
    }
}