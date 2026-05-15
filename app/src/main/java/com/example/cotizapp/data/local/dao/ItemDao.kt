package com.example.cotizapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.cotizapp.data.local.entity.ItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {

    @Insert
    suspend fun insert(
        item: ItemEntity
    )

    @Update
    suspend fun update(
        item: ItemEntity
    )

    @Delete
    suspend fun delete(
        item: ItemEntity
    )

    @Query("SELECT * FROM items")
    fun getAll(): Flow<List<ItemEntity>>
}