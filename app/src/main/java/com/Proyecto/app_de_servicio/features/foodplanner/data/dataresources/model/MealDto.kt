package com.Proyecto.app_de_servicio.features.foodplanner.data.datasources.model

import com.google.gson.annotations.SerializedName

data class MealDto(
    val idMeal: String,
    val strMeal: String,
    val strMealThumb: String,
    val strCategory: String?,
    val strInstructions: String?
)

