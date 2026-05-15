package com.example.cotizapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.cotizapp.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {

    @Insert
    suspend fun insert(
        category: CategoryEntity
    )

    @Update
    suspend fun update(
        category: CategoryEntity
    )

    @Delete
    suspend fun delete(
        category: CategoryEntity
    )

    @Query("SELECT * FROM categories")
    fun getAll(): Flow<List<CategoryEntity>>
}