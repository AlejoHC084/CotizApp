package com.example.cotizapp.presentation.categories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cotizapp.data.local.entity.CategoryEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(

    viewModel: CategoriesViewModel =
        hiltViewModel()
) {

    val categories by viewModel.categories.collectAsState()

    var categoryName by remember {

        mutableStateOf("")
    }

    var editingCategory by remember {

        mutableStateOf<CategoryEntity?>(null)
    }

    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text(
                        text = "Categorías"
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

            OutlinedTextField(

                value = categoryName,

                onValueChange = {

                    categoryName = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {

                    Text(
                        text =
                            if (editingCategory == null)
                                "Nueva categoría"
                            else
                                "Editar categoría"
                    )
                }
            )

            Button(

                onClick = {

                    if (categoryName.isNotBlank()) {

                        if (editingCategory == null) {

                            viewModel.insertCategory(
                                categoryName
                            )

                        } else {

                            viewModel.updateCategory(

                                editingCategory!!.copy(
                                    name = categoryName
                                )
                            )

                            editingCategory = null
                        }

                        categoryName = ""
                    }
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(

                    text =
                        if (editingCategory == null)
                            "Guardar categoría"
                        else
                            "Actualizar categoría"
                )
            }

            LazyColumn(

                contentPadding =
                    PaddingValues(vertical = 8.dp),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                items(categories) { category ->

                    Card(

                        modifier =
                            Modifier.fillMaxWidth(),

                        elevation =
                            CardDefaults.cardElevation(
                                defaultElevation = 4.dp
                            )
                    ) {

                        Column(

                            modifier =
                                Modifier.padding(16.dp),

                            verticalArrangement =
                                Arrangement.spacedBy(8.dp)
                        ) {

                            Text(
                                text = category.name
                            )

                            Row(

                                horizontalArrangement =
                                    Arrangement.spacedBy(8.dp)
                            ) {

                                TextButton(

                                    onClick = {

                                        editingCategory =
                                            category

                                        categoryName =
                                            category.name
                                    }
                                ) {

                                    Text(
                                        text = "Editar"
                                    )
                                }

                                TextButton(

                                    onClick = {

                                        viewModel
                                            .deleteCategory(
                                                category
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
                }
            }
        }
    }
}