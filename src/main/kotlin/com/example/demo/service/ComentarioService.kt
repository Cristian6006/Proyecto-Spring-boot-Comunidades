package com.example.demo.service

import com.example.demo.model.Comentario
import com.example.demo.repository.ComentarioRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class ComentarioService {

    @Autowired
    lateinit var comentarioRepository: ComentarioRepository

    fun comentar(comentario: Comentario): Comentario {
        return comentarioRepository.save(comentario)
    }

    fun listarPorAviso(avisoId: Int): List<Comentario> {
        return comentarioRepository.findByAvisoId(avisoId)
    }
}
