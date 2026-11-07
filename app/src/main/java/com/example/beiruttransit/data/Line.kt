package com.example.beiruttransit.data

import kotlinx.serialization.Serializable

@Serializable
data class Line(
    val id: String,
    val name: String,
    val stops: List<String>,
    val times: List<String>
)
