package com.masape.popmatch.data.remote

import com.masape.popmatch.data.model.TmbdPagedResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface TmbdApiService{
    @GET("trending/all/week")
    suspend fun obtenerTendencias(
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES"
    ): Response<TmbdPagedResponse>

    @GET("search/multi")
    suspend fun buscarContenido(
        @Query("api_key") apiKey: String,
        @Query("query") query: String,
        @Query("language") language: String = "es-ES",
        @Query("include_adult") includeAdult: Boolean = false
    ): Response<TmbdPagedResponse>
}