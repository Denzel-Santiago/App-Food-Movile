package com.Proyecto.app_de_servicio.features.foodplanner.data.datasources

import com.Proyecto.app_de_servicio.features.foodplanner.data.datasources.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApi {

    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") query: String
    ): MealResponse
}
