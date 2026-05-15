package com.example.cotizapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "items"
)
data class ItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,

    val description: String,

    val price: Double,

    val imagePath: String? = null,

    val categoryId: Int,

    val isUnique: Boolean
)