package com.example.domain

import kotlinx.serialization.Serializable

@Serializable
data class Well(
    val id: String,
    val name: String,
    val location: String,
    val status: String,
    val pressure: Double?,
    val temperature: Double?
)
