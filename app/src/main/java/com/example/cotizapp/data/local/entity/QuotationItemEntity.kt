package com.example.cotizapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "quotation_items"
)
data class QuotationItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val quotationId: Int,

    val itemId: Int,

    val quantity: Int,

    val price: Double
)