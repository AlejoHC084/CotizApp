package com.example.cotizapp.presentation.quotations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cotizapp.data.local.entity.QuotationEntity
import com.example.cotizapp.data.local.entity.QuotationItemEntity
import com.example.cotizapp.data.repository.CategoryRepository
import com.example.cotizapp.data.repository.ItemRepository
import com.example.cotizapp.data.repository.QuotationRepository
import com.example.cotizapp.presentation.quotations.model.CartItem
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class QuotationViewModel @Inject constructor(

    private val quotationRepository:
    QuotationRepository,

    private val itemRepository:
    ItemRepository,

    private val categoryRepository:
    CategoryRepository
) : ViewModel() {

    val categories =
        categoryRepository
            .getAll()
            .stateIn(

                scope = viewModelScope,

                started =
                    SharingStarted.WhileSubscribed(
                        5000
                    ),

                initialValue = emptyList()
            )

    val items =
        itemRepository
            .getAll()
            .stateIn(

                scope = viewModelScope,

                started =
                    SharingStarted.WhileSubscribed(
                        5000
                    ),

                initialValue = emptyList()
            )

    private val _cart =
        MutableStateFlow<MutableList<CartItem>>(

            mutableListOf()
        )

    val cart =
        _cart.asStateFlow()

    fun addItem(

        itemId: Int,

        quantity: Int
    ) {

        val item =
            items.value.find {

                it.id == itemId
            } ?: return

        val currentCart =
            _cart.value.toMutableList()

        val existingItem =
            currentCart.find {

                it.item.id == itemId
            }

        if (existingItem != null) {

            val index =
                currentCart.indexOf(
                    existingItem
                )

            currentCart[index] =
                existingItem.copy(

                    quantity =
                        existingItem.quantity +
                                quantity
                )

        } else {

            currentCart.add(

                CartItem(

                    item = item,

                    quantity = quantity
                )
            )
        }

        _cart.value =
            currentCart
    }

    fun removeItem(
        itemId: Int
    ) {

        _cart.value =
            _cart.value
                .filter {

                    it.item.id != itemId
                }
                .toMutableList()
    }

    fun getTotal(): Double {

        return _cart.value.sumOf {

            it.item.price *
                    it.quantity
        }
    }

    suspend fun saveQuotation(): Int {

        val quotationId =
            quotationRepository
                .insertQuotation(

                    QuotationEntity(

                        total =
                            getTotal()
                    )
                ).toInt()

        val quotationItems =
            _cart.value.map {

                QuotationItemEntity(

                    quotationId =
                        quotationId,

                    itemId =
                        it.item.id,

                    quantity =
                        it.quantity,

                    price =
                        it.item.price
                )
            }

        quotationRepository
            .insertQuotationItems(
                quotationItems
            )

        _cart.value =
            mutableListOf()

        return quotationId
    }
}