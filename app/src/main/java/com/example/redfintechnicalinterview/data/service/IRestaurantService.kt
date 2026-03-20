package com.example.redfintechnicalinterview.data.service

import com.example.redfintechnicalinterview.data.models.Restaurant
import kotlinx.coroutines.flow.Flow

interface IRestaurantService {
    fun fetchRestaurants(location: Pair<Double, Double>? = null): Flow<List<Restaurant>>
    fun fetchRestaurant(id: String): Flow<Restaurant>
}
