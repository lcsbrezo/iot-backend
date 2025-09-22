package com.iot.iot_backend.controller

import com.iot.iot_backend.model.Usuario
import com.iot.iot_backend.repository.UsuarioRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/usuarios")
class UsuarioController(private val usuarioRepository: UsuarioRepository) {

    @GetMapping
    fun getAllUsuarios(): List<Usuario> = usuarioRepository.findAll()

    @PostMapping
    fun createUsuario(@RequestBody usuario: Usuario): Usuario =
        usuarioRepository.save(usuario)

    @GetMapping("/{username}")
    fun getUsuario(@PathVariable username: String): Usuario? =
        usuarioRepository.findByUsername(username)
}
