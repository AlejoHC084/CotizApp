package com.example.cotizapp.presentation.quotations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.launch

@OptIn(
    ExperimentalMaterial3Api::class
)
@Composable
fun QuotationScreen(

    viewModel: QuotationViewModel =
        hiltViewModel()
) {

    val categories by
    viewModel.categories.collectAsState()

    val items by
    viewModel.items.collectAsState()

    val cart by
    viewModel.cart.collectAsState()

    val scope =
        rememberCoroutineScope()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Cotización"
                    )
                }
            )
        }
    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            categories.forEach { category ->

                item {

                    Text(
                        text = category.name
                    )
                }

                val categoryItems =
                    items.filter {

                        it.categoryId ==
                                category.id
                    }

                items(categoryItems) { item ->

                    var quantity by remember {

                        mutableIntStateOf(1)
                    }

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        elevation =
                            CardDefaults
                                .cardElevation(
                                    defaultElevation = 4.dp
                                )
                    ) {

                        Column(

                            modifier =
                                Modifier.padding(16.dp),

                            verticalArrangement =
                                Arrangement.spacedBy(
                                    8.dp
                                )
                        ) {

                            Text(
                                text = item.title
                            )

                            Text(
                                text = item.description
                            )

                            Text(
                                text =
                                    "$ ${item.price}"
                            )

                            OutlinedTextField(

                                value =
                                    quantity.toString(),

                                onValueChange = {

                                    quantity =
                                        it.toIntOrNull()
                                            ?: 1
                                },

                                modifier =
                                    Modifier.fillMaxWidth(),

                                label = {

                                    Text(
                                        text = "Cantidad"
                                    )
                                }
                            )

                            Button(

                                onClick = {

                                    viewModel.addItem(

                                        itemId =
                                            item.id,

                                        quantity =
                                            quantity
                                    )
                                },

                                modifier =
                                    Modifier.fillMaxWidth()
                            ) {

                                Text(
                                    text =
                                        "Agregar"
                                )
                            }
                        }
                    }
                }

                item {

                    HorizontalDivider()
                }
            }

            item {

                Text(
                    text = "Carrito"
                )
            }

            items(cart) { cartItem ->

                Card(

                    modifier =
                        Modifier.fillMaxWidth()
                ) {

                    Row(

                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(
                                text =
                                    cartItem.item.title
                            )

                            Text(
                                text =
                                    "Cantidad: ${cartItem.quantity}"
                            )

                            Text(
                                text =
                                    "$ ${
                                        cartItem.item.price *
                                                cartItem.quantity
                                    }"
                            )
                        }

                        Button(

                            onClick = {

                                viewModel.removeItem(
                                    cartItem.item.id
                                )
                            }
                        ) {

                            Text(
                                text = "Eliminar"
                            )
                        }
                    }
                }
            }

            item {

                Text(
                    text =
                        "TOTAL: $ ${viewModel.getTotal()}"
                )
            }

            item {

                Button(

                    onClick = {

                        scope.launch {

                            viewModel.saveQuotation()
                        }
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                ) {

                    Text(
                        text =
                            "Guardar cotización"
                    )
                }
            }
        }
    }
}