package com.masape.popmatch.data.remote

import com.masape.popmatch.data.model.UsuarioLoginRequest
import com.masape.popmatch.data.model.UsuarioRegistroRequest
import com.masape.popmatch.data.model.UsuarioResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface PopMatchApiService{
    @POST("auth/registro")
    suspend fun registrarUsuario(
        @Body request: UsuarioRegistroRequest
    ): Response<UsuarioResponse>

    @POST("auth/login")
    suspend fun iniciarSesion(
        @Body request: UsuarioLoginRequest
    ): Response<UsuarioResponse>
}