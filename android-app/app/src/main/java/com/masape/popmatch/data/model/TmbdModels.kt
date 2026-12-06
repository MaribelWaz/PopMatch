package com.masape.popmatch.data.model

import com.google.gson.annotations.SerializedName
import java.io.Serial

data class TmbdPagedResponse(
    val page: Int,
    val results: List<TmbdMediaDto>
)

data class TmbdMediaDto(
    val id: Int,
    @SerializedName("media_type") val mediaType: String?,
    val title: String?,
    val name: String?,
    val overview: String?,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("release_date") val releaseDate: String?,
    @SerializedName("first_air_date") val firstAirDate: String?,
    @SerializedName("vote_average") val voteAverage: Double?
){
    val tituloFinal: String
        get() = title ?: name ?: "Sin título"
    val tipoNormalizado: String
        get() = if (mediaType == "tv") "TV" else "MOVIE"
    val anioEstreno: String
        get() = (releaseDate ?: firstAirDate)?.take(4) ?: ""
    val posterFullUrl: String?
        get() = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }
}