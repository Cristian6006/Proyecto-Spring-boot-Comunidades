package com.example.demo.service

import com.example.demo.model.Aviso
import com.example.demo.repository.AvisoRepository
import com.example.demo.repository.UsuarioRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class AvisoService {

    @Autowired
    lateinit var usuarioRepository: UsuarioRepository

    @Autowired
    lateinit var avisoRepository: AvisoRepository



    private fun enviarNotificacionSimulada(aviso: Aviso) {
        println("=============================================================")
        println("ENVIANDO CORREO A LOS VECINOS...")
        println("Asunto: Nuevo aviso de categoria: ${aviso.categoria?.nombre}")
        println("Mensaje: ${aviso.titulo} - ${aviso.descripcion}")
        println("=============================================================")
    }

    fun marcarComoAtendido(id: Int): Aviso? {
        val avisoExistente = avisoRepository.findById(id).orElse(null)

        if(avisoExistente != null) {
            avisoExistente.estado = "ATENDIDO"
            return avisoRepository.save(avisoExistente)
        }
        return null
    }



    fun obtenerById (id: Int): Aviso? {
        return avisoRepository.findById(id).orElse(null)
    }

    fun listarPorComunidad(comunidadId: Int): List<Aviso> {
        return avisoRepository.findByComunidadId(comunidadId)
    }

    fun publicarAviso(aviso: Aviso): Aviso {
        val usuarioId = aviso.usuario?.id ?: throw IllegalArgumentException("El aviso debe tener un usuario")

        val usuarioEncontrado = usuarioRepository.findById(usuarioId)
            .orElseThrow { IllegalArgumentException("Usuario no encontrado") }


        val comunidadDelUsuario = usuarioEncontrado.comunidad
            ?: throw IllegalArgumentException("El usuario no pertenece a ninguna comunidad y no puede publicar.")

        val avisoParaGuardar = aviso.copy(
            comunidad = comunidadDelUsuario,
            usuario = usuarioEncontrado
        )

        val avisoGuardado = avisoRepository.save(avisoParaGuardar)

        enviarNotificacionSimulada(avisoGuardado)

        return avisoGuardado
    }

}