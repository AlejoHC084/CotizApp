package com.example.cotizapp.presentation.quotations

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cotizapp.data.local.entity.ItemEntity

@OptIn(
    ExperimentalMaterial3Api::class
)
@Composable
fun QuotationItemsScreen(

    navController: NavController,

    categoryId: Int,

    viewModel: QuotationViewModel
) {

    val items by
    viewModel.items.collectAsState()

    val cart by
    viewModel.cart.collectAsState()

    var selectedItem by remember {

        mutableStateOf<ItemEntity?>(null)
    }

    var quantity by remember {

        mutableStateOf("1")
    }

    val filteredItems =
        if (categoryId == -1) {

            items

        } else {

            items.filter {

                it.categoryId == categoryId
            }
        }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Productos"
                    )
                }
            )
        },

        floatingActionButton = {

            FloatingActionButton(

                onClick = {

                    navController.navigate(
                        "cart"
                    ) {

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
                .padding(12.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp),

            horizontalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            items(filteredItems) { item ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            if (item.isUnique) {

                                viewModel.addItem(

                                    itemId = item.id,

                                    quantity = 1
                                )

                            } else {

                                selectedItem = item

                                quantity = "1"
                            }
                        },

                    elevation =
                        CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                ) {

                    Column(

                        modifier =
                            Modifier.padding(12.dp),

                        verticalArrangement =
                            Arrangement.spacedBy(
                                8.dp
                            )
                    ) {

                        if (
                            !item.imagePath.isNullOrBlank()
                        ) {

                            Image(

                                painter =
                                    rememberAsyncImagePainter(
                                        item.imagePath
                                    ),

                                contentDescription =
                                    item.title,

                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .height(140.dp),

                                contentScale =
                                    ContentScale.Crop
                            )
                        }

                        Text(
                            text = item.title
                        )

                        Text(
                            text =
                                "$ ${item.price}"
                        )
                    }
                }
            }
        }

        if (selectedItem != null) {

            AlertDialog(

                onDismissRequest = {

                    selectedItem = null
                },

                title = {

                    Text(
                        text =
                            "Agregar producto"
                    )
                },

                text = {

                    Column {

                        Text(
                            text =
                                selectedItem!!.title
                        )

                        OutlinedTextField(

                            value =
                                quantity.toString(),

                            onValueChange = {

                                quantity =
                                    it
                            },

                            label = {

                                Text(
                                    text =
                                        "Cantidad"
                                )
                            }
                        )
                    }
                },

                confirmButton = {

                    Button(

                        onClick = {

                            viewModel.addItem(

                                itemId =
                                    selectedItem!!.id,

                                quantity =
                                    quantity.toInt()
                            )

                            selectedItem = null
                        }
                    ) {

                        Text(
                            text =
                                "Agregar"
                        )
                    }
                },

                dismissButton = {

                    Button(

                        onClick = {

                            selectedItem = null
                        }
                    ) {

                        Text(
                            text =
                                "Cancelar"
                        )
                    }
                }
            )
        }
    }
}