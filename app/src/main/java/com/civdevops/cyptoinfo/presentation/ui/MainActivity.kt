package com.civdevops.cyptoinfo.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.civdevops.cyptoinfo.common.Constants
import com.civdevops.cyptoinfo.presentation.Screen
import com.civdevops.cyptoinfo.presentation.coindetails.CoinDetailsScreen
import com.civdevops.cyptoinfo.presentation.coinlist.CoinListScreen
import com.civdevops.cyptoinfo.presentation.ui.theme.CryptoAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CryptoAppTheme(
                isSystemInDarkTheme()
            ) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Screen.CoinListScreen.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(route = Screen.CoinListScreen.route) {
                            CoinListScreen(navController = navController)
                        }

                        composable(route = Screen.CoinDetailsScreen.route + "/{${Constants.PARAM_COIN_ID}}") {
                            CoinDetailsScreen()
                        }
                    }
                }
            }
        }
    }
}