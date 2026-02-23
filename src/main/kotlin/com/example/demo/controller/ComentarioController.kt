package com.example.demo.controller

import com.example.demo.model.Comentario
import com.example.demo.service.ComentarioService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/comentarios")
class ComentarioController {

    @Autowired
    lateinit var comentarioService: ComentarioService

    @PostMapping
    fun crear(@RequestBody comentario: Comentario): ResponseEntity<Comentario> {
        val nuevoComentario = comentarioService.comentar(comentario)
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoComentario)
    }

    @GetMapping("/aviso/{avisoId}")
    fun listar(@PathVariable avisoId: Int): List<Comentario> {
        return comentarioService.listarPorAviso(avisoId)
    }
}