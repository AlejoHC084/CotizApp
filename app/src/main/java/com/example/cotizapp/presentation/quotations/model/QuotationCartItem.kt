package com.example.cotizapp.presentation.quotations.model

import com.example.cotizapp.data.local.entity.ItemEntity

data class QuotationCartItem(

    val item: ItemEntity,

    val quantity: Int
)