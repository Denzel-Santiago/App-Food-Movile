package com.Proyecto.app_de_servicio.features.foodplanner.data.repositories

import com.Proyecto.app_de_servicio.core.network.RetrofitClient
import com.Proyecto.app_de_servicio.features.foodplanner.data.datasources.MealApi
import com.Proyecto.app_de_servicio.features.foodplanner.data.datasources.mapper.toDomain
import com.Proyecto.app_de_servicio.features.foodplanner.domain.entities.Meal
import com.Proyecto.app_de_servicio.features.foodplanner.domain.repositories.MealRepository

class MealRepositoryImpl : MealRepository {

    private val api =
        RetrofitClient.api.create(MealApi::class.java)

    override suspend fun searchMeals(query: String): List<Meal> {
        return api.searchMeals(query).meals.map {
            it.toDomain()
        }
    }
}
