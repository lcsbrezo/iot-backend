package com.iot.iot_backend.model

import jakarta.persistence.*

@Entity
@Table(name = "dispositivos")
data class Dispositivo(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val nombre: String,

    @Column(nullable = false)
    val tipo: String,

    @Column(nullable = false)
    var estado: Boolean = false
)

