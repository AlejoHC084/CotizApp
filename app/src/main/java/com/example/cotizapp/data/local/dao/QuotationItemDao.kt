package com.example.cotizapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.cotizapp.data.local.entity.QuotationItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuotationItemDao {

    @Insert
    suspend fun insertAll(
        items: List<QuotationItemEntity>
    )

    @Query(
        """
        SELECT * FROM quotation_items
        WHERE quotationId = :quotationId
        """
    )
    fun getByQuotationId(
        quotationId: Int
    ): Flow<List<QuotationItemEntity>>
}