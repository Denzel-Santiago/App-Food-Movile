package com.Proyecto.app_de_servicio.features.foodplanner.domain.entities

data class Meal(
    val idMeal: String,
    val strMeal: String,
    val strMealThumb: String,
    val strCategory: String?,
    val strInstructions: String?
)
