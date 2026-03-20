package com.example.redfintechnicalinterview.data.cache

import com.example.redfintechnicalinterview.data.models.Restaurant
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CacheService(private val dao: RestaurantDao) {

    fun getRestaurants(): Flow<List<Restaurant>> =
        dao.getAll().map { entities -> entities.map { it.toRestaurant() } }

    fun getRestaurant(id: String): Flow<Restaurant?> =
        dao.getById(id).map { it?.toRestaurant() }

    suspend fun saveRestaurants(restaurants: List<Restaurant>) =
        dao.insertAll(restaurants.map { RestaurantEntity.fromRestaurant(it) })

    suspend fun saveRestaurant(restaurant: Restaurant) =
        dao.insert(RestaurantEntity.fromRestaurant(restaurant))

    suspend fun clearCache() = dao.clearAll()
}
