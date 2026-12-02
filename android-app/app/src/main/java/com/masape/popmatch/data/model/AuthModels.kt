package com.masape.popmatch.data.model

import com.google.gson.annotations.SerializedName

data class UsuarioRegistroRequest(
    val username: String,
    val email: String,
    val password: String,
    @SerializedName("avatar_id") val avatarId: Int = 1
)

data class UsuarioLoginRequest(
    val email: String,
    val password: String
)

data class UsuarioResponse(
    val id: Int,
    val username: String,
    val email: String,
    @SerializedName("avatar_id") val avatarId: Int,
    @SerializedName("perfil_publico") val perfilPublico: Boolean

)