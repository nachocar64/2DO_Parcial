package com.example.a2do_parcial.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a2do_parcial.data.repository.ExploradorRepository
import com.example.a2do_parcial.data.repository.MercadoRepository
import com.example.a2do_parcial.ui.explorador.ExploradorScreen
import com.example.a2do_parcial.ui.explorador.ExploradorViewModel
import com.example.a2do_parcial.ui.mercado.MercadoScreen
import com.example.a2do_parcial.ui.mercado.MercadoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            SecondaryTabRow(selectedTabIndex = if (rutaActual == "explorador") 1 else 0) {
                Tab(
                    selected = rutaActual != "explorador",
                    onClick = {
                        if (rutaActual == "explorador") {
                            navController.popBackStack("mercado", inclusive = false, saveState = true)
                        }
                    },
                    text = { Text("Mercado") },
                )
                Tab(
                    selected = rutaActual == "explorador",
                    onClick = {
                        navController.navigate("explorador") {
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    text = { Text("Explorador") },
                )
            }

            NavHost(
                navController = navController,
                startDestination = "mercado",
                modifier = Modifier.weight(1f),
            ) {
                composable("mercado") {
                    val mercadoViewModel = viewModel<MercadoViewModel> {
                        MercadoViewModel(MercadoRepository())
                    }
                    MercadoScreen(mercadoViewModel)
                }
                composable("explorador") {
                    val exploradorViewModel = viewModel<ExploradorViewModel> {
                        ExploradorViewModel(ExploradorRepository())
                    }
                    ExploradorScreen(exploradorViewModel)
                }
            }
        }
    }
}
