package com.iot.iot_backend.repository

import com.iot.iot_backend.model.Calendario
import org.springframework.data.jpa.repository.JpaRepository

interface CalendarioRepository : JpaRepository<Calendario, Long>
