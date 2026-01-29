package com.example.manulcollector.network.dto

data class ManulPostDto(
    val id: Int? = null,
    val title: String,
    val description: String,
    val imageUrl: String,
    val rating: Int,
    val createdAt: Long
)
