package com.masape.popmatch.ui.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.masape.popmatch.data.model.TmbdMediaDto
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator

@Composable
fun ExploreScreen(
    viewModel: ExploreViewModel = viewModel(),
    onMediaClick: (TmbdMediaDto) -> Unit = {}
){
    val state = viewModel.uiState
    val listaMostrada = when (state.filtroTipo){
        "MOVIE" -> state.contenidos.filter { it.tipoNormalizado == "MOVIE" }
        "TV" -> state.contenidos.filter { it.tipoNormalizado == "TV"}
        else -> state.contenidos
    }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp)
    ) {
        Spacer (modifier = Modifier.height(16.dp))

        Text(
            text = if (state.queryBusqueda.isBlank()) "Tendencias de la semana" else "Resultados",
            style= MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = state.queryBusqueda,
            onValueChange = { viewModel.onQueryChange(it)},
            placeholder = { Text("Buscar películas o series...")},
            leadingIcon = { Icon(
                Icons.Default.Search,
                contentDescription = null
            )},
            trailingIcon = {
                if (state.queryBusqueda.isNotEmpty()){
                    IconButton(onClick = {
                        viewModel.onQueryChange("")
                    }){
                        Icon(
                            Icons.Default.Clear,
                            contentDescription = "Limpiar búsqueda"
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth()

        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val filtros = listOf("TODOS" to "Todo", "MOVIE" to "Películas", "TV" to "Series")
            filtros.forEach { (clave, etiqueta) ->
                FilterChip(
                    selected = state.filtroTipo == clave,
                    onClick = { viewModel.cambiarFiltro(clave)},
                    label = { Text(etiqueta)}
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        when {
            state.isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
            state.errorMessage != null -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = state.errorMessage, color = MaterialTheme.colorScheme.error)
                }
            }
            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(listaMostrada, key = { "${it.tipoNormalizado}_${it.id}" }) { media ->
                        MediaPosterCard(media = media, onClick = { onMediaClick(media) })
                    }
                }
            }
        }
    }
}

@Composable
fun MediaPosterCard(
    media: TmbdMediaDto,
    onClick: () -> Unit
){
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
            .clickable() { onClick()}
    ) {
        Column{
            Box(
                modifier = Modifier.fillMaxWidth()
                    .height(230.dp)
            ){
                AsyncImage(
                    model = media.posterFullUrl,
                    contentDescription = media.tituloFinal,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                )

                Surface(
                    color = MaterialTheme.colorScheme.background.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.align(Alignment.TopEnd)
                        .padding(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal =  6.dp, vertical = 3.dp)
                    ){
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = String.format("%.1f", media.voteAverage ?: 0.0),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
            Column(
                modifier = Modifier.padding(10.dp)
            ) {
                Text(
                    text= media.tituloFinal,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text= "${if (media.tipoNormalizado == "TV") "Serie" else "Película"} · ${media.anioEstreno}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}