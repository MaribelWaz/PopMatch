package com.masape.popmatch.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.masape.popmatch.data.model.UsuarioLoginRequest
import com.masape.popmatch.data.model.UsuarioRegistroRequest
import com.masape.popmatch.data.model.UsuarioResponse
import com.masape.popmatch.data.remote.RetrofitClient
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val usuarioActual: UsuarioResponse? = null,
    val errorMessage: String?= null
)

class AuthViewModel : ViewModel(){

    var uiState by mutableStateOf(AuthUiState())
        private set
    fun limpiarError(){
        uiState = uiState.copy(errorMessage = null)
    }

    fun iniciarSesion(email: String, password: String){
        if(email.isBlank() || password.isBlank()){
            uiState = uiState.copy(errorMessage = "Rellena todos los campos.")
            return
        }

        viewModelScope.launch{
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try{
                val response = RetrofitClient.popMatchApi.iniciarSesion(
                    UsuarioLoginRequest(email = email.trim(), password = password)
                )
                if (response.isSuccessful && response.body() != null){
                    uiState = uiState.copy(
                        isLoading = false,
                        usuarioActual = response.body()
                    )
                }else{
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = "Correo o contraseña incorrectos."
                    )
                }
            }catch (e: Exception){
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = "No se pudo conectar con el servidor. ¿Está FastAPI arrancado?"
                )
            }
        }
    }

    fun registrarUsuario(username: String, email: String, password: String, confirmPassword: String){
        if(username.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()){
            uiState = uiState.copy(errorMessage = "Completa todos los campos para poder registrarte.")
            return
        }
        if (password != confirmPassword){
            uiState = uiState.copy(errorMessage = "Las contraseñas no coinciden.")
            return
        }
        viewModelScope.launch{
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try{
                val response = RetrofitClient.popMatchApi.registrarUsuario(
                    UsuarioRegistroRequest(
                        username = username.trim(),
                        email = email.trim(),
                        password = password
                    )
                )
                if(response.isSuccessful && response.body() != null){
                    uiState = uiState.copy(
                        isLoading = false,
                        usuarioActual = response.body()
                    )
                }else{
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = "El usuario o el correo ya existen."
                    )
                }
            }catch (e: Exception){
                e.printStackTrace()
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = "Error de conexión con el servidor."
                )
            }
        }
    }

    fun cerrarSesion(){
        uiState = AuthUiState()
    }
}