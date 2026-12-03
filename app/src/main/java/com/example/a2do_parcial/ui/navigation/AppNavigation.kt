package com.example.a2do_parcial.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a2do_parcial.data.local.MercadoDatabase
import com.example.a2do_parcial.data.remote.RetrofitClient
import com.example.a2do_parcial.data.repository.ExploradorRepository
import com.example.a2do_parcial.data.repository.MercadoRepository
import com.example.a2do_parcial.ui.explorador.ExploradorScreen
import com.example.a2do_parcial.ui.explorador.ExploradorViewModel
import com.example.a2do_parcial.ui.mercado.MercadoScreen
import com.example.a2do_parcial.ui.mercado.MercadoViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavHost(navController = navController, startDestination = "mercado") {
                composable("mercado") {
                    val mercadoViewModel = viewModel<MercadoViewModel> {
                        val database = MercadoDatabase.obtener(context)
                        MercadoViewModel(
                            MercadoRepository(
                                productosApi = RetrofitClient.dummyJsonApiService,
                                tiposCambioApi = RetrofitClient.frankfurterApiService,
                                productoDao = database.productoDao(),
                                tipoCambioDao = database.tipoCambioDao(),
                            ),
                        )
                    }
                    MercadoScreen(mercadoViewModel) { navController.navigate("explorador") }
                }

                composable("explorador") {
                    val exploradorViewModel = viewModel<ExploradorViewModel> {
                        ExploradorViewModel(
                            ExploradorRepository(
                                productosApi = RetrofitClient.dummyJsonApiService,
                                publicacionesApi = RetrofitClient.jsonPlaceholderApiService,
                            ),
                        )
                    }
                    ExploradorScreen(exploradorViewModel) { navController.popBackStack() }
                }
            }
        }
    }
}
