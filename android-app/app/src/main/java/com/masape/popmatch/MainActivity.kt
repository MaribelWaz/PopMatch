package com.masape.popmatch

import com.masape.popmatch.ui.explore.ExploreScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.masape.popmatch.data.model.TmbdMediaDto
import com.masape.popmatch.data.model.UsuarioResponse
import com.masape.popmatch.ui.auth.AuthViewModel
import com.masape.popmatch.ui.auth.LoginScreen
import com.masape.popmatch.ui.auth.RegisterScreen
import com.masape.popmatch.ui.theme.PopMatchTheme
import com.masape.popmatch.ui.explore.MediaDetailScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PopMatchTheme {
                    PopMatchApp()
                }
            }
        }
    }

@Composable
fun PopMatchApp(authViewModel: AuthViewModel = viewModel()){
    val authState = authViewModel.uiState
    var mostrandoRegistro by remember{ mutableStateOf(false) }

    if(authState.usuarioActual == null){
        if(mostrandoRegistro){
            RegisterScreen(
                viewModel = authViewModel,
                onNavigateBackToLogin = { mostrandoRegistro = false }
            )
        }else{
            LoginScreen(
                viewModel = authViewModel,
                onNavigateToRegister = { mostrandoRegistro = true }
            )
        }
    }else{
        MainScaffold(
            usuario = authState.usuarioActual,
            onCerrarSesion = { authViewModel.cerrarSesion()}
        )
    }
}

private data class NavItem(val label: String, val icon: ImageVector)

@Composable
fun MainScaffold(
    usuario: UsuarioResponse,
    onCerrarSesion: () -> Unit
) {
    var tabSeleccionada by remember { mutableStateOf(0) }
    var mediaSeleccionada by remember { mutableStateOf<TmbdMediaDto?>(null) }

    val items = listOf(
        NavItem("Explorar", Icons.Default.Explore),
        NavItem("Biblioteca", Icons.Default.Bookmarks),
        NavItem("Swipe", Icons.Default.LocalFireDepartment),
        NavItem("Matches", Icons.Default.Favorite),
        NavItem("Perfil", Icons.Default.Person)
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                items.forEachIndexed { index, item ->
                    val esSwipe = index == 2
                    NavigationBarItem(
                        selected = tabSeleccionada == index,
                        onClick = {
                            tabSeleccionada = index
                            mediaSeleccionada = null
                        },
                        icon = {
                            if (esSwipe) {
                                Image(
                                    painter = painterResource(id = R.drawable.logo_popmatch),
                                    contentDescription = item.label,
                                    modifier = Modifier.size(32.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label,
                                    modifier = Modifier.size(24.dp),
                                    tint = if (tabSeleccionada == index) MaterialTheme.colorScheme.onSurface
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        },
                        label = {
                            Text(
                                text = item.label,
                                fontWeight = if (esSwipe) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = if (esSwipe) androidx.compose.ui.graphics.Color.Transparent
                            else MaterialTheme.colorScheme.secondaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
        ) {
            if (mediaSeleccionada != null) {
                MediaDetailScreen(
                    media = mediaSeleccionada!!,
                    onBack = { mediaSeleccionada = null }
                )
            } else {
                when (tabSeleccionada) {
                    0 -> ExploreScreen(
                        onMediaClick = { media -> mediaSeleccionada = media }
                    )

                    else -> {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Hola, @${usuario.username}",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Pestaña actual: ${items[tabSeleccionada].label}",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (tabSeleccionada == 4) {
                                Spacer(modifier = Modifier.height(24.dp))
                                OutlinedButton(onClick = onCerrarSesion) {
                                    Text("Cerrar Sesión")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun MainScaffoldPreview() {
        PopMatchTheme {
            val usuarioDemo = UsuarioResponse(
                id = 1,
                username = "maribel",
                email = "maribel@popmatch.app",
                avatarId = 1,
                perfilPublico = true
            )
            MainScaffold(
                usuario = usuarioDemo,
                onCerrarSesion = {}
            )
        }
    }