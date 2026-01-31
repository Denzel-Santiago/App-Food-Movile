package com.Proyecto.app_de_servicio.features.foodplanner.domain.repositories

import com.Proyecto.app_de_servicio.features.foodplanner.domain.entities.Meal

interface MealRepository {
    suspend fun searchMeals(query: String): List<Meal>
}
