package com.masape.popmatch.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "http://127.0.0.1:8000/"
    private const val TMDB_BASE_URL = "https://api.themoviedb.org/3/"

    val popMatchApi: PopMatchApiService by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PopMatchApiService::class.java)
    }

    val tmbdApi: TmbdApiService by lazy{
        Retrofit.Builder()
            .baseUrl(TMDB_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TmbdApiService::class.java)
    }
}