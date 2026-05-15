package com.example.cotizapp.presentation.quotations.model

import com.example.cotizapp.data.local.entity.ItemEntity

data class CartItem(

    val item: ItemEntity,

    val quantity: Int
)