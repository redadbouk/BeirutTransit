package com.example.beiruttransit.data

import kotlinx.serialization.Serializable

@Serializable
data class Line(
    val name: String,
    val stops: List<String>,
    val times: List<String>
)
