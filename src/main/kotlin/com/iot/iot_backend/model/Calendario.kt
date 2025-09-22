package com.iot.iot_backend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "calendario")
data class Calendario(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    @JoinColumn(name = "dispositivo_id", nullable = false)
    val dispositivo: Dispositivo,

    @Column(nullable = false)
    val accion: Boolean, // true = encender, false = apagar

    @Column(nullable = false)
    val hora: LocalDateTime
)
