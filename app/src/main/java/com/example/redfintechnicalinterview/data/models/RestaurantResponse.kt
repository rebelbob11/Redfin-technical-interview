package com.example.redfintechnicalinterview.data.models

import java.util.Date

/// API response wrapper
data class RestaurantsResponse(
    val restaurants: List<Restaurant>,
    val timestamp: Date
)