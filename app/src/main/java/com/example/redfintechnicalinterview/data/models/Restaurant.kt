package com.example.redfintechnicalinterview.data.models

// MARK: - Models
/// Contract represents an API restaurant with its details
data class Restaurant(
    val id: String,
    val name: String,
    val description: String,
    val cuisineType: String,
    val latitude: Double,
    val longitude: Double,
    val imageURL: String?,
    val isOpen: Boolean,
    val rating: Double?
)