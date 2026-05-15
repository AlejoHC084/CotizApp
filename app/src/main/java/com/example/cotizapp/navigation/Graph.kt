package com.example.cotizapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cotizapp.presentation.categories.CategoriesScreen
import com.example.cotizapp.presentation.history.HistoryScreen
import com.example.cotizapp.presentation.home.HomeScreen
import com.example.cotizapp.presentation.items.ItemsScreen
import com.example.cotizapp.presentation.navigation.Routes
import com.example.cotizapp.presentation.quotations.CartScreen
import com.example.cotizapp.presentation.quotations.QuotationCategoriesScreen
import com.example.cotizapp.presentation.quotations.QuotationItemsScreen
import com.example.cotizapp.presentation.quotations.QuotationViewModel


@Composable
fun AppGraph() {

    val navController =
        rememberNavController()

    NavHost(

        navController = navController,

        startDestination =
            Routes.Home.route
    ) {

        composable(
            Routes.Home.route
        ) {

            HomeScreen(
                navController = navController
            )
        }

        composable(
            Routes.Items.route
        ) {

            ItemsScreen()
        }

        composable(
            Routes.Categories.route
        ) {

            CategoriesScreen()
        }

        composable(
            Routes.QuotationCategories.route
        ) {

            QuotationCategoriesScreen(
                navController = navController
            )
        }

        composable(
            Routes.QuotationItems.route
        ) { backStackEntry ->

            val parentEntry =
                remember(backStackEntry) {

                    navController.getBackStackEntry(
                        Routes.QuotationCategories.route
                    )
                }

            val viewModel: QuotationViewModel =
                hiltViewModel(parentEntry)

            val categoryId =
                backStackEntry.arguments
                    ?.getString("categoryId")
                    ?.toIntOrNull()
                    ?: -1

            QuotationItemsScreen(

                navController =
                    navController,

                categoryId =
                    categoryId,

                viewModel =
                    viewModel
            )
        }

        composable(
            Routes.Cart.route
        ) { backStackEntry ->

            val parentEntry =
                remember(backStackEntry) {

                    navController.getBackStackEntry(
                        Routes.QuotationCategories.route
                    )
                }

            val viewModel: QuotationViewModel =
                hiltViewModel(parentEntry)

            CartScreen(
                navController = navController,
                viewModel = viewModel

            )
        }

        composable(
            Routes.QuotationsHistory.route
        ) {

            HistoryScreen()
        }
    }
}