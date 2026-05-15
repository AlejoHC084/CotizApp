package com.example.cotizapp.presentation.quotations

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(
    ExperimentalMaterial3Api::class
)
@Composable
fun QuotationCategoriesScreen(

    navController: NavController,

    viewModel: QuotationViewModel =
        hiltViewModel()
) {

    val categories by
    viewModel.categories.collectAsState()

    val cart by
    viewModel.cart.collectAsState()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Categorías"
                    )
                }
            )
        },

        floatingActionButton = {

            FloatingActionButton(

                onClick = {

                    navController.navigate(
                        "cart"
                    ){

                        launchSingleTop = true
                    }
                }
            ) {

                Text(
                    text =
                        "${cart.size}"
                )
            }
        }
    ) { padding ->

        LazyVerticalGrid(

            columns =
                GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp),

            horizontalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            item {

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            navController.navigate(
                                "quotation_items/-1"
                            ){

                                launchSingleTop = true
                            }
                        },

                    elevation =
                        CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                ) {

                    Column(

                        modifier =
                            Modifier.padding(24.dp)
                    ) {

                        Text(
                            text = "Todos"
                        )
                    }
                }
            }

            items(categories) { category ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            navController.navigate(
                                "quotation_items/${category.id}"
                            ){

                                launchSingleTop = true
                            }
                        },

                    elevation =
                        CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                ) {

                    Column(

                        modifier =
                            Modifier.padding(24.dp)
                    ) {

                        Text(
                            text = category.name
                        )
                    }
                }
            }
        }
    }
}