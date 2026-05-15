package com.example.cotizapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "quotations"
)
data class QuotationEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val total: Double,

    val createdAt: Long =
        System.currentTimeMillis()
)