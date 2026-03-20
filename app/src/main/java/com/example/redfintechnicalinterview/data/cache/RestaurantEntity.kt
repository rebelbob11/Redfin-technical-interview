package com.example.redfintechnicalinterview.data.cache

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.redfintechnicalinterview.data.models.Restaurant

@Entity(tableName = "restaurants")
data class RestaurantEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "description") val description: String,
    @ColumnInfo(name = "cuisine_type") val cuisineType: String,
    @ColumnInfo(name = "latitude") val latitude: Double,
    @ColumnInfo(name = "longitude") val longitude: Double,
    @ColumnInfo(name = "image_url") val imageURL: String?,
    @ColumnInfo(name = "is_open") val isOpen: Boolean,
    @ColumnInfo(name = "rating") val rating: Double?,
    @ColumnInfo(name = "cached_at") val cachedAt: Long = System.currentTimeMillis()
) {
    fun toRestaurant() = Restaurant(
        id = id,
        name = name,
        description = description,
        cuisineType = cuisineType,
        latitude = latitude,
        longitude = longitude,
        imageURL = imageURL,
        isOpen = isOpen,
        rating = rating
    )

    companion object {
        fun fromRestaurant(restaurant: Restaurant) = RestaurantEntity(
            id = restaurant.id,
            name = restaurant.name,
            description = restaurant.description,
            cuisineType = restaurant.cuisineType,
            latitude = restaurant.latitude,
            longitude = restaurant.longitude,
            imageURL = restaurant.imageURL,
            isOpen = restaurant.isOpen,
            rating = restaurant.rating
        )
    }
}
