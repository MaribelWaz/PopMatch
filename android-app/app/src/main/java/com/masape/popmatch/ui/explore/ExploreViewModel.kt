package com.masape.popmatch.ui.explore

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.masape.popmatch.data.model.TmbdMediaDto
import com.masape.popmatch.data.remote.RetrofitClient
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.masape.popmatch.BuildConfig

data class ExploreUiState(
    val isLoading: Boolean = false,
    val contenidos: List<TmbdMediaDto> = emptyList(),
    val queryBusqueda: String = "",
    val filtroTipo: String = "TDOOS",
    val errorMessage: String? = null
)

class ExploreViewModel : ViewModel(){

    var uiState by mutableStateOf(ExploreUiState())
            private set
    private var searchJob: Job? = null

    init {
        cargarTendencias()
    }

    fun cargarTendencias(){
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try{
                val response = RetrofitClient.tmbdApi.obtenerTendencias(
                    apiKey = BuildConfig.TMBD_API_KEY
                )
                if (response.isSuccessful && response.body() != null){
                    val filtrados = response.body()!!.results.filter{
                        it.mediaType == "movie" || it.mediaType == "tv"
                    }
                    uiState = uiState.copy(isLoading = false, contenidos = filtrados)
                }else{
                    uiState = uiState.copy(
                        isLoading = false,
                        errorMessage = "Error al cargar catálogo de TMBD (${response.code()})."

                    )
                }
            }catch (e: Exception){
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = "Sin conexión con TMBD."
                )
            }
        }
    }

    fun onQueryChange(nuevaQuery: String){
        uiState = uiState.copy(queryBusqueda = nuevaQuery)
        searchJob?.cancel()

        if (nuevaQuery.isBlank()){
            cargarTendencias()
            return
        }

        searchJob = viewModelScope.launch {
            delay(400)
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try{
                val response = RetrofitClient.tmbdApi.buscarContenido(
                    apiKey = BuildConfig.TMBD_API_KEY,
                    query = nuevaQuery.trim()
                )
                if(response.isSuccessful && response.body() != null){
                    val filtrados = response.body()!!.results.filter{
                        it.mediaType == "movie" || it.mediaType == "tv"
                    }
                    uiState = uiState.copy(isLoading = false, contenidos = filtrados)
                }else{
                    uiState = uiState.copy(isLoading = false, errorMessage = "Error en la búsqueda.")
                }
            }catch (e: Exception){
                uiState = uiState.copy(isLoading = false, errorMessage = "Error de red al buscar.")
            }
        }
    }

    fun cambiarFiltro(nuevoFiltro: String){
        uiState = uiState.copy(filtroTipo = nuevoFiltro)
    }
}
