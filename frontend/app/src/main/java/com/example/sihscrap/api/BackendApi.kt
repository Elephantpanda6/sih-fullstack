package com.example.sihscrap.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class RateResponse(
    val code: String,
    val name: String,
    val current_spot_rate: Double
)

data class RecyclerOut(
    val name: String,
    val address: String,
    val latitude: Double,
    val longitude: Double
)

data class NearestRecyclerItem(
    val recycler: RecyclerOut,
    val distance_km: Double,
    val google_maps_directions_url: String
)

data class NearestRecyclersResponse(
    val nearby_recyclers: List<NearestRecyclerItem>
)

interface BackendApi {
    @GET("/api/v1/rates")
    suspend fun getLiveRates(): List<RateResponse>

    @GET("/api/v1/recyclers/nearest")
    suspend fun getNearestRecyclers(@Query("lat") lat: Double, @Query("lon") lon: Double): NearestRecyclersResponse
}

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:8000"

    val instance: BackendApi by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(BackendApi::class.java)
    }
}
