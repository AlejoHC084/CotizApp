package com.example.cotizapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.cotizapp.data.local.dao.CategoryDao
import com.example.cotizapp.data.local.dao.ItemDao
import com.example.cotizapp.data.local.dao.QuotationDao
import com.example.cotizapp.data.local.dao.QuotationItemDao
import com.example.cotizapp.data.local.entity.CategoryEntity
import com.example.cotizapp.data.local.entity.ItemEntity
import com.example.cotizapp.data.local.entity.QuotationEntity
import com.example.cotizapp.data.local.entity.QuotationItemEntity

@Database(

    entities = [

        CategoryEntity::class,

        ItemEntity::class,

        QuotationEntity::class,

        QuotationItemEntity::class
    ],

    version = 2,

    exportSchema = false
)
abstract class AppDatabase :
    RoomDatabase() {

    abstract fun categoryDao():
            CategoryDao

    abstract fun itemDao():
            ItemDao

    abstract fun quotationDao():
            QuotationDao

    abstract fun quotationItemDao():
            QuotationItemDao
}