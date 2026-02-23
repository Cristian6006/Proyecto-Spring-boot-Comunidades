package com.example.demo.controller

import com.example.demo.model.Aviso
import com.example.demo.service.AvisoService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/avisos")
class AvisoController {

    @Autowired
    lateinit var avisoService: AvisoService

    @PostMapping
    fun publicar(@RequestBody aviso: Aviso): ResponseEntity<Aviso> {
        val nuevoAviso = avisoService.publicarAviso(aviso)
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoAviso)
    }


    @PutMapping("/{id}/atender")
    fun atender(@PathVariable id: Int): ResponseEntity<Any> {
        val avisoActualizado = avisoService.marcarComoAtendido(id)

        return if (avisoActualizado != null) {
            ResponseEntity.ok(avisoActualizado)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aviso no encontrado")
        }
    }

    @Autowired
    lateinit var avisoRepository: com.example.demo.repository.AvisoRepository

    @DeleteMapping("/{id}")
    fun borrar(@PathVariable id: Int): ResponseEntity<Any> {
        if (avisoRepository.existsById(id)) {
            avisoRepository.deleteById(id)
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Aviso eliminado correctamente")
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Aviso no encontrado")
    }

    @GetMapping("/{id}")
    fun obtenerId(@PathVariable id: Int): Aviso? {
        return avisoService.obtenerById(id)
    }

    @GetMapping("/comunidad/{comunidadId}")
    fun listarPorComunidad(@PathVariable comunidadId: Int): List<Aviso> {
        return avisoService.listarPorComunidad(comunidadId)
    }
}