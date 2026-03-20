package com.example.redfintechnicalinterview.data.service

import com.example.redfintechnicalinterview.data.models.NetworkError
import com.example.redfintechnicalinterview.data.models.Restaurant
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Current service that handles API calls (NO offline support)
// Note: In a real Android app, this would be an interface implemented by a Retrofit service
// and network calls would be executed on a background Coroutine Dispatcher (e.g., Dispatchers.IO)
class RestaurantService : IRestaurantService {
    private val baseURL = "https://api.restaurants.com/v1"

    // Fetches all restaurants from the API
    // - Parameter location: Optional location to filter nearby restaurants (lat, lon)
    override fun fetchRestaurants(location: Pair<Double, Double>?): Flow<List<Restaurant>> = flow {
        var urlString = "$baseURL/restaurants"
        if (location != null) {
            urlString += "?lat=${location.first}&lon=${location.second}&radius=5000"
        }
        // Placeholder for actual network call using Retrofit/OkHttp/Moshi/Gson on Dispatchers.IO
        throw NetworkError.NetworkUnavailable // Simulate network failure for demonstration
    }

    // Fetches a single restaurant by ID
    // - Parameter id: The restaurant ID
    override fun fetchRestaurant(id: String): Flow<Restaurant> = flow {
        // Placeholder for actual network call
        throw NetworkError.NetworkUnavailable // Simulate network failure for demonstration
    }
}