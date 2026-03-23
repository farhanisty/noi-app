package com.farhanisty.noi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.farhanisty.noi.ui.route.SetupNavGraph
import com.farhanisty.noi.ui.theme.NoiTheme

class MainActivity : ComponentActivity() {
    private lateinit var navHostController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoiTheme {
                navHostController = rememberNavController()
                SetupNavGraph(navHostController)
            }
        }
    }
}