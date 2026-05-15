package com.example.cotizapp.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cotizapp.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(

    navController: NavController
) {

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "CotizApp"
                    )
                }
            )
        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            Button(

                onClick = {

                    navController.navigate(
                        Routes.Categories.route
                    ){

                        launchSingleTop = true
                    }
                },

                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Categorías"
                )
            }

            Button(

                onClick = {

                    navController.navigate(
                        Routes.Items.route
                    ){

                        launchSingleTop = true
                    }
                },

                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Ítems"
                )
            }

            Button(

                onClick = {
                    navController.navigate(
                        Routes.QuotationCategories.route
                    )
                },

                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Realizar cotización"
                )
            }

            Button(

                onClick = {

                },

                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Text(
                    text =
                        "Historial cotizaciones"
                )
            }

            Button(

                onClick = {

                },

                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Configuración"
                )
            }
        }
    }
}