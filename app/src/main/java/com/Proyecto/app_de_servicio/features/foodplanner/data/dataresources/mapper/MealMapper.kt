package com.Proyecto.app_de_servicio.features.foodplanner.data.datasources.mapper

import com.Proyecto.app_de_servicio.features.foodplanner.data.datasources.model.MealDto
import com.Proyecto.app_de_servicio.features.foodplanner.domain.entities.Meal

fun MealDto.toDomain(): Meal {
    return Meal(
        idMeal = idMeal,
        strMeal = strMeal,
        strMealThumb = strMealThumb,
        strCategory = strCategory,
        strInstructions = strInstructions
    )
}
