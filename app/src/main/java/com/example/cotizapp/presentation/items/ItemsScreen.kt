package com.example.cotizapp.presentation.items

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.cotizapp.core.utils.CameraUtils
import com.example.cotizapp.data.local.entity.ItemEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemsScreen(

    viewModel: ItemsViewModel =
        hiltViewModel()
) {

    val items by viewModel.items.collectAsState()

    val categories by viewModel.categories.collectAsState()

    val context = LocalContext.current

    var title by remember {

        mutableStateOf("")
    }

    var description by remember {

        mutableStateOf("")
    }

    var price by remember {

        mutableStateOf("")
    }

    var isUnique by remember {

        mutableStateOf(false)
    }

    var expanded by remember {

        mutableStateOf(false)
    }

    var selectedCategoryId by remember {

        mutableStateOf<Int?>(null)
    }

    var selectedCategoryName by remember {

        mutableStateOf("")
    }

    var imageUri by remember {

        mutableStateOf<Uri?>(null)
    }

    var editingItem by remember {

        mutableStateOf<ItemEntity?>(null)
    }

    val imagePickerLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.GetContent()

        ) { uri ->

            imageUri = uri
        }

    val cameraImageUri = remember {

        CameraUtils.createImageUri(context)
    }

    val cameraLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.TakePicture()

        ) { success ->

            if (success) {

                imageUri = cameraImageUri
            }
        }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Ítems"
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
                Arrangement.spacedBy(12.dp),

            contentPadding =
                PaddingValues(bottom = 32.dp)
        ) {

            item {

                OutlinedTextField(

                    value = title,

                    onValueChange = {

                        title = it
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    label = {

                        Text("Título")
                    }
                )
            }

            item {

                OutlinedTextField(

                    value = description,

                    onValueChange = {

                        description = it
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    label = {

                        Text("Descripción")
                    }
                )
            }

            item {

                OutlinedTextField(

                    value = price,

                    onValueChange = {

                        price = it
                    },

                    modifier =
                        Modifier.fillMaxWidth(),

                    label = {

                        Text("Precio")
                    }
                )
            }

            item {

                ExposedDropdownMenuBox(

                    expanded = expanded,

                    onExpandedChange = {

                        expanded = !expanded
                    }
                ) {

                    OutlinedTextField(

                        value = selectedCategoryName,

                        onValueChange = {},

                        readOnly = true,

                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),

                        label = {

                            Text("Categoría")
                        },

                        trailingIcon = {

                            ExposedDropdownMenuDefaults
                                .TrailingIcon(
                                    expanded = expanded
                                )
                        }
                    )

                    DropdownMenu(

                        expanded = expanded,

                        onDismissRequest = {

                            expanded = false
                        }
                    ) {

                        categories.forEach { category ->

                            DropdownMenuItem(

                                text = {

                                    Text(category.name)
                                },

                                onClick = {

                                    selectedCategoryId =
                                        category.id

                                    selectedCategoryName =
                                        category.name

                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }

            item {

                Row(

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Checkbox(

                        checked = isUnique,

                        onCheckedChange = {

                            isUnique = it
                        }
                    )

                    Text(
                        text = "Ítem único"
                    )
                }
            }

            item {

                Button(

                    onClick = {

                        imagePickerLauncher.launch(
                            "image/*"
                        )
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = "Seleccionar imagen"
                    )
                }
            }

            item {

                Button(

                    onClick = {

                        cameraLauncher.launch(
                            cameraImageUri
                        )
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = "Tomar foto"
                    )
                }
            }

            item {

                imageUri?.let { uri ->

                    AsyncImage(

                        model = uri,

                        contentDescription = null,

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp),

                        contentScale =
                            ContentScale.Crop
                    )
                }
            }

            item {

                Button(

                    onClick = {

                        val parsedPrice =
                            price.toDoubleOrNull()

                        if (
                            title.isNotBlank() &&
                            parsedPrice != null &&
                            selectedCategoryId != null
                        ) {

                            if (editingItem == null) {

                                viewModel.insertItem(

                                    title = title,

                                    description = description,

                                    price = parsedPrice,

                                    categoryId =
                                        selectedCategoryId!!,

                                    isUnique = isUnique,

                                    imagePath =
                                        imageUri?.toString()
                                )

                            } else {

                                viewModel.updateItem(

                                    editingItem!!.copy(

                                        title = title,

                                        description = description,

                                        price = parsedPrice,

                                        categoryId =
                                            selectedCategoryId!!,

                                        isUnique = isUnique,

                                        imagePath =
                                            imageUri?.toString()
                                    )
                                )

                                editingItem = null
                            }

                            title = ""

                            description = ""

                            price = ""

                            selectedCategoryName = ""

                            selectedCategoryId = null

                            isUnique = false

                            imageUri = null
                        }
                    },

                    modifier =
                        Modifier.fillMaxWidth()
                ) {

                    Text(

                        text =
                            if (editingItem == null)
                                "Guardar ítem"
                            else
                                "Actualizar ítem"
                    )
                }
            }

            items(items) { item ->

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

                        item.imagePath?.let {

                            AsyncImage(

                                model = it,

                                contentDescription = null,

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp),

                                contentScale =
                                    ContentScale.Crop
                            )
                        }

                        Text(
                            text = item.title
                        )

                        Text(
                            text = item.description
                        )

                        Text(
                            text = "$ ${item.price}"
                        )

                        Text(
                            text =
                                if (item.isUnique)
                                    "Ítem único"
                                else
                                    "Múltiples unidades"
                        )

                        Row(

                            horizontalArrangement =
                                Arrangement.spacedBy(8.dp)
                        ) {

                            Button(

                                onClick = {

                                    editingItem = item

                                    title = item.title

                                    description =
                                        item.description

                                    price =
                                        item.price.toString()

                                    selectedCategoryId =
                                        item.categoryId

                                    selectedCategoryName =
                                        categories.firstOrNull {

                                            it.id ==
                                                    item.categoryId

                                        }?.name ?: ""

                                    isUnique =
                                        item.isUnique

                                    imageUri =
                                        item.imagePath?.let {

                                            Uri.parse(it)
                                        }
                                }
                            ) {

                                Text(
                                    text = "Editar"
                                )
                            }

                            Button(

                                onClick = {

                                    viewModel.deleteItem(
                                        item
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