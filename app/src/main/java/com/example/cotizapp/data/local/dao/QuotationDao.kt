package com.example.cotizapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.cotizapp.data.local.entity.QuotationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuotationDao {

    @Insert
    suspend fun insert(
        quotation: QuotationEntity
    ): Long

    @Query(
        """
        SELECT * FROM quotations
        ORDER BY createdAt DESC
        """
    )
    fun getAll():
            Flow<List<QuotationEntity>>
}