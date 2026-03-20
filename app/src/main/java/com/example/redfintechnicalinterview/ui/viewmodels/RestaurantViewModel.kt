package com.example.redfintechnicalinterview.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.redfintechnicalinterview.data.models.Restaurant
import com.example.redfintechnicalinterview.data.service.RestaurantService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/// Example ViewModel showing current usage pattern
class RestaurantListViewModel(
    private val service: RestaurantService = RestaurantService()
) : ViewModel() { // Extend Jetpack ViewModel

    private val _restaurants = MutableStateFlow<List<Restaurant>>(emptyList())
    val restaurants: StateFlow<List<Restaurant>> = _restaurants
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage
    fun loadRestaurants() {
// Use Coroutine Scope tied to ViewModel lifecycle
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                _restaurants.value = service.fetchRestaurants()
                _isLoading.value = false
            } catch (error: Exception) {
                _isLoading.value = false
                _errorMessage.value = "Failed to load restaurants:=${error.localizedMessage}"
// TODO: Currently, if network fails, user sees nothing
// No offline support means poor UX in low connectivity
//                scenarios
            }
        }
    }
    fun refresh() {
        loadRestaurants()
    }
}