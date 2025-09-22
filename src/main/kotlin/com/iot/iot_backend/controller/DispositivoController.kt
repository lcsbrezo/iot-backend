package com.iot.iot_backend.controller

import com.iot.iot_backend.model.Dispositivo
import com.iot.iot_backend.repository.DispositivoRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/dispositivos")
class DispositivoController(private val dispositivoRepository: DispositivoRepository) {

    @GetMapping
    fun getAll(): List<Dispositivo> = dispositivoRepository.findAll()

    @PostMapping
    fun create(@RequestBody dispositivo: Dispositivo): Dispositivo =
        dispositivoRepository.save(dispositivo)

    @PutMapping("/{id}")
    fun updateEstado(@PathVariable id: Long, @RequestParam estado: Boolean): Dispositivo? {
        val disp = dispositivoRepository.findById(id).orElse(null) ?: return null
        disp.estado = estado
        return dispositivoRepository.save(disp)
    }
}
