package com.example.demo.controller

import com.example.demo.model.Usuario
import com.example.demo.service.UsuarioService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/usuarios")
class UsuarioController {

    @Autowired
    lateinit var usuarioService: UsuarioService

    @PostMapping("/registro")
    fun registrar(@RequestBody usuario: Usuario): ResponseEntity<Any> {
        return try {
            val nuevoUsuario = usuarioService.registrarUsuario(usuario)
            ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().body(mapOf("error" to e.message))
        }
    }

    @PostMapping("/login")
    fun login(@RequestBody loginRequest: LoginRequest): ResponseEntity<Any> {
        val usuario = usuarioService.autenticar(loginRequest.email, loginRequest.password)
        return if (usuario != null) {
            ResponseEntity.ok(mapOf("mensaje" to "Login exitoso", "usuarioId" to usuario.id))
        } else {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mapOf("error" to "Credenciales invalidas"))
        }
    }

    @GetMapping
    fun listar(): List<Usuario> {
        return usuarioService.listarTodos()
    }

    @GetMapping("/{id}")
    fun getId(@PathVariable id: Int): Usuario? = usuarioService.obtenerPorId(id)

    @PutMapping("/{id}")
    fun actualizar(@PathVariable id: Int, @RequestBody usuario: Usuario): ResponseEntity<Any> {
        val resultado = usuarioService.actualizarUsuario(id, usuario)
        return if (resultado != null) {
            ResponseEntity.status(HttpStatus.NO_CONTENT).body("Usuario actualizado")
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(mapOf("error" to "Usuario no encontrado"))
        }
    }

    @DeleteMapping("/{id}")
    fun borrar(@PathVariable id: Int): ResponseEntity<Any> {
        val borrado = usuarioService.borrarUsuario(id)
        return if (borrado) {
            ResponseEntity.status(HttpStatus.NO_CONTENT).body("Usuario eliminado")
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(mapOf("error" to "Usuario no encontrado"))
        }
    }

}

data class LoginRequest(
    val email: String,
    val password: String
)

