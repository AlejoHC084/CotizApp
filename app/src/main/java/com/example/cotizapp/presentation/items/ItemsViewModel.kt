package com.example.cotizapp.presentation.items

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cotizapp.data.local.entity.ItemEntity
import com.example.cotizapp.data.repository.CategoryRepository
import com.example.cotizapp.data.repository.ItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ItemsViewModel @Inject constructor(

    private val itemRepository: ItemRepository,

    private val categoryRepository: CategoryRepository
) : ViewModel() {

    val items = itemRepository
        .getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val categories = categoryRepository
        .getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insertItem(
        title: String,
        description: String,
        price: Double,
        categoryId: Int,
        isUnique: Boolean,
        imagePath: String?
    ) {

        viewModelScope.launch {

            itemRepository.insert(

                ItemEntity(

                    title = title,

                    description = description,

                    price = price,

                    imagePath = imagePath,

                    categoryId = categoryId,

                    isUnique = isUnique
                )
            )
        }
    }

    fun updateItem(
        item: ItemEntity
    ) {

        viewModelScope.launch {

            itemRepository.update(item)
        }
    }

    fun deleteItem(
        item: ItemEntity
    ) {

        viewModelScope.launch {

            itemRepository.delete(item)
        }
    }
}