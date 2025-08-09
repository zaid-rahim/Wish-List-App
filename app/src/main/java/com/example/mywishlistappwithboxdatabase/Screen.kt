package com.example.mywishlistappwithboxdatabase

sealed class Screen (val route: String) {
    object Home : Screen(route = "home_screen")
    object AddWish : Screen(route = "add_wish_screen")

}