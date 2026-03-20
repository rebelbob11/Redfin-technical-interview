package com.example.redfintechnicalinterview.data.mediator

import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.redfintechnicalinterview.data.cache.CacheService
import com.example.redfintechnicalinterview.data.models.Restaurant
import com.example.redfintechnicalinterview.data.service.IRestaurantService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class RestaurantRemoteMediator(
    private val service: IRestaurantService,
    private val cacheService: CacheService,
    private val connectivityManager: ConnectivityManager
) {

    // Returns a Flow that always emits from the database as the source of truth.
    // If online, simultaneously fetches from the network and updates the cache,
    // which triggers the database Flow to re-emit with fresh data.
    // If offline, the database Flow continues emitting whatever is cached.
    fun getRestaurants(location: Pair<Double, Double>? = null): Flow<List<Restaurant>> =
        channelFlow {
            // Always stream from cache — Room re-emits automatically on any DB change
            launch {
                cacheService.getRestaurants().collect { send(it) }
            }

            // If online, fetch from network and update cache in parallel
            if (isOnline()) {
                service.fetchRestaurants(location).collect { restaurants ->
                    cacheService.saveRestaurants(restaurants)
                }
            }
        }

    fun getRestaurant(id: String): Flow<Restaurant?> = channelFlow {
        // Always stream single restaurant from cache
        launch {
            cacheService.getRestaurant(id).collect { send(it) }
        }

        // If online, fetch fresh data and update cache
        if (isOnline()) {
            service.fetchRestaurant(id).collect { restaurant ->
                cacheService.saveRestaurant(restaurant)
            }
        }
    }

    private fun isOnline(): Boolean {
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
