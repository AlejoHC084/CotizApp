package com.example.cotizapp.presentation.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cotizapp.data.local.entity.CategoryEntity
import com.example.cotizapp.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class CategoriesViewModel @Inject constructor(

    private val repository: CategoryRepository
) : ViewModel() {

    val categories = repository
        .getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insertCategory(
        name: String
    ) {

        viewModelScope.launch {

            repository.insert(

                CategoryEntity(
                    name = name
                )
            )
        }
    }

    fun updateCategory(
        category: CategoryEntity
    ) {

        viewModelScope.launch {

            repository.update(category)
        }
    }

    fun deleteCategory(
        category: CategoryEntity
    ) {

        viewModelScope.launch {

            repository.delete(category)
        }
    }
}