package com.example.cotizapp.data.repository

import com.example.cotizapp.data.local.dao.ItemDao
import com.example.cotizapp.data.local.entity.ItemEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ItemRepository @Inject constructor(

    private val itemDao: ItemDao
) {

    suspend fun insert(
        item: ItemEntity
    ) {

        itemDao.insert(item)
    }

    suspend fun update(
        item: ItemEntity
    ) {

        itemDao.update(item)
    }

    suspend fun delete(
        item: ItemEntity
    ) {

        itemDao.delete(item)
    }

    fun getAll(): Flow<List<ItemEntity>> {

        return itemDao.getAll()
    }
}