package com.example.mywishlistappwithboxdatabase

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun Navigaton(viewModel:WishViewModel= viewModel(),navController:NavHostController= rememberNavController()){
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Home Screen
        composable(route = Screen.Home.route) {
            HomeView(
                viewModel= viewModel,
                navController= navController
            )
        }
        // Add/Edit Wish Screen
        composable(route = Screen.AddWish.route + "/{id}",
            arguments = listOf(
                navArgument("id"){
                    type= NavType.LongType
                    defaultValue=0L
                    nullable=false
                }
            )
            ) {entry->
            val id=if (entry.arguments !=null) entry.arguments!!.getLong("id") else 0L
            AddEditDetailView(
                id = id, // Assuming 0 for new wish
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}