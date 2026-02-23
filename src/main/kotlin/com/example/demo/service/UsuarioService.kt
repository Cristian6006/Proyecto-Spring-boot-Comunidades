package com.example.demo.service

import com.example.demo.model.Usuario
import com.example.demo.repository.UsuarioRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class UsuarioService {

    @Autowired
    lateinit var usuarioRepository: UsuarioRepository

    fun registrarUsuario(usuario: Usuario): Usuario {
        val email = usuario.email ?: throw IllegalArgumentException("El email es obligatorio para registrarse")

        if(usuarioRepository.existsByEmail(email)) {
            throw IllegalArgumentException("El email ${usuario.email} ya esta registrado en el vecindario.")
        }

        if (usuario.nombre == null || usuario.password == null || usuario.direccion == null) {
            throw IllegalArgumentException("Faltan datos obligatorios (nombre, password o dirección)")
        }

        return usuarioRepository.save(usuario)
    }

    fun autenticar(email: String, password: String): Usuario? {
        val usuarioEncontrado = usuarioRepository.findByEmail(email)

        if (usuarioEncontrado != null && usuarioEncontrado.password == password) {
            return usuarioEncontrado
        }
        return null
    }

    fun listarTodos(): List<Usuario> {
        return usuarioRepository.findAll()
    }

    fun obtenerPorId(id: Int): Usuario? {
        return usuarioRepository.findById(id).orElse(null)
    }

    fun borrarUsuario(id: Int): Boolean {
        if(usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id)
            return true
        }
        return false
    }

    fun actualizarUsuario(id: Int, usuario: Usuario): Usuario? {
        if (usuarioRepository.existsById(id)) {
            val usuarioActualizado = usuario.copy(id = id)
            return usuarioRepository.save(usuarioActualizado)
        }
        return null
    }
}