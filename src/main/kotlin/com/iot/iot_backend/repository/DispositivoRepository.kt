package com.iot.iot_backend.repository

import com.iot.iot_backend.model.Dispositivo
import org.springframework.data.jpa.repository.JpaRepository

interface DispositivoRepository : JpaRepository<Dispositivo, Long>
