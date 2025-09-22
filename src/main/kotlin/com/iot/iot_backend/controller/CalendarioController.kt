package com.iot.iot_backend.controller

import com.iot.iot_backend.model.Calendario
import com.iot.iot_backend.repository.CalendarioRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/calendario")
class CalendarioController(private val calendarioRepository: CalendarioRepository) {

    @GetMapping
    fun getAll(): List<Calendario> = calendarioRepository.findAll()

    @PostMapping
    fun create(@RequestBody calendario: Calendario): Calendario =
        calendarioRepository.save(calendario)
}