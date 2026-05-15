package com.example.cotizapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "business"
)
data class BusinessEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val ownerName: String,

    val phone: String,

    val businessName: String,

    val logoPath: String? = null
)