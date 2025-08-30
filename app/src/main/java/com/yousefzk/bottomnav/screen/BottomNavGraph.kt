package com.yousefzk.bottomnav.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.yousefzk.bottomnav.nav.Screen

@Composable
fun BottomNavGraph(navController : NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
    ){
        composable(route = Screen.Home.route){
            HomeScreen()
        }
        composable(route = Screen.Profile.route){
            ProfileScreen()
        }
        composable(route = Screen.Settings.route){
            SettingsScreen()
        }

    }
}