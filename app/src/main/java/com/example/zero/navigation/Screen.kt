package com.example.zero.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Advisor : Screen("advisor", "Advisor", Icons.Default.Info)
    object Tracker : Screen("tracker", "Tracker", Icons.Default.List)
    object Markets : Screen("markets", "Markets", Icons.Default.ShoppingCart)
    object Profile : Screen("profile", "Profile", Icons.Default.AccountCircle)
}
