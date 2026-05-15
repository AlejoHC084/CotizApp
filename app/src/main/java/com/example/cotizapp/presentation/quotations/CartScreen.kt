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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.cotizapp.core.utils.PdfGenerator
import com.example.cotizapp.core.utils.ShareUtils
import com.example.cotizapp.presentation.navigation.Routes
import kotlinx.coroutines.launch

@OptIn(
    ExperimentalMaterial3Api::class
)
@Composable
fun CartScreen(

    navController: NavController,

    viewModel: QuotationViewModel
) {

    val cart by
    viewModel.cart.collectAsState()

    val scope =
        rememberCoroutineScope()

    val context =
        LocalContext.current

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Carrito"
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
                Arrangement.spacedBy(12.dp)
        ) {

            LazyColumn(

                modifier =
                    Modifier.weight(1f),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                items(cart) { cartItem ->

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        elevation =
                            CardDefaults.cardElevation(
                                defaultElevation = 4.dp
                            )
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
                                    text =
                                        "Eliminar"
                                )
                            }
                        }
                    }
                }
            }

            Text(
                text =
                    "TOTAL: $ ${viewModel.getTotal()}"
            )

            Button(

                onClick = {

                    scope.launch {

                        val cartCopy =
                            cart.toList()

                        val total =
                            viewModel.getTotal()

                        viewModel.saveQuotation()

                        val file =

                            PdfGenerator
                                .generateQuotationPdf(

                                    context =
                                        context,

                                    cart =
                                        cartCopy,

                                    total =
                                        total
                                )

                        ShareUtils.sharePdf(

                            context =
                                context,

                            file = file
                        )

                        navController.navigate(
                            Routes.Home.route
                        ) {

                            popUpTo(
                                Routes.Home.route
                            ) {

                                inclusive = false
                            }

                            launchSingleTop = true
                        }
                    }
                },

                modifier =
                    Modifier.fillMaxWidth()
            ) {

                Text(
                    text =
                        "Finalizar y compartir"
                )
            }
        }
    }
}