package com.Proyecto.app_de_servicio.features.foodplanner.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Proyecto.app_de_servicio.features.foodplanner.data.repositories.MealRepositoryImpl
import com.Proyecto.app_de_servicio.features.foodplanner.domain.entities.Meal
import com.Proyecto.app_de_servicio.features.foodplanner.domain.usecases.SearchMealsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {

    private val repository = MealRepositoryImpl()
    private val searchMealsUseCase = SearchMealsUseCase(repository)

    // -------- LISTA PRINCIPAL --------
    private val _meals = MutableStateFlow<List<Meal>>(emptyList())
    val meals: StateFlow<List<Meal>> = _meals

    // -------- SELECCIÓN --------
    private val _selectedMeal = MutableStateFlow<Meal?>(null)
    val selectedMeal: StateFlow<Meal?> = _selectedMeal

    // -------- FAVORITOS --------
    private val _favorites = MutableStateFlow<List<Meal>>(emptyList())
    val favorites: StateFlow<List<Meal>> = _favorites

    init {
        searchMeals("chicken")
    }

    // 🔍 BUSCAR (SEGURO)
    fun searchMeals(query: String) {
        viewModelScope.launch {
            try {
                _meals.value = emptyList() // limpia antes
                val result = searchMealsUseCase(query)
                _meals.value = result ?: emptyList()
            } catch (e: Exception) {
                _meals.value = emptyList()
            }
        }
    }

    // 📌 SELECCIONAR MEAL (desde cualquier lista)
    fun selectMeal(mealId: String) {
        _selectedMeal.value =
            _meals.value.find { it.idMeal == mealId }
                ?: _favorites.value.find { it.idMeal == mealId }
    }

    // ❤️ FAVORITOS (POR ID)
    fun toggleFavorite(meal: Meal) {
        val current = _favorites.value.toMutableList()

        if (current.any { it.idMeal == meal.idMeal }) {
            current.removeAll { it.idMeal == meal.idMeal }
        } else {
            current.add(meal)
        }

        _favorites.value = current
    }

    fun isFavorite(mealId: String): Boolean {
        return _favorites.value.any { it.idMeal == mealId }
    }
}
