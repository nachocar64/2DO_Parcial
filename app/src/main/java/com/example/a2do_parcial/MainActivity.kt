package com.example.a2do_parcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a2do_parcial.ui.navigation.AppNavigation
import com.example.a2do_parcial.ui.theme._2DO_ParcialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _2DO_ParcialTheme {
                AppNavigation()
            }
        }
    }
}
