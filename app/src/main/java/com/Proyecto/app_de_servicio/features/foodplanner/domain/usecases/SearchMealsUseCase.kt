package com.Proyecto.app_de_servicio.features.foodplanner.domain.usecases

import com.Proyecto.app_de_servicio.features.foodplanner.domain.repositories.MealRepository

class SearchMealsUseCase(
    private val repository: MealRepository
) {
    suspend operator fun invoke(query: String) =
        repository.searchMeals(query)
}
