package com.example.zero.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.zero.screens.AdvisorScreen
import com.example.zero.screens.HomeScreen
import com.example.zero.screens.MarketsScreen
import com.example.zero.screens.ProfileScreen
import com.example.zero.screens.TrackerScreen

@Composable
fun Navigation(navController: NavHostController) {
    NavHost(navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen() }
        composable(Screen.Advisor.route) { AdvisorScreen() }
        composable(Screen.Tracker.route) { TrackerScreen() }
        composable(Screen.Markets.route) { MarketsScreen() }
        composable(Screen.Profile.route) { ProfileScreen() }
    }
}