package com.example.cotizapp.data.repository

import com.example.cotizapp.data.local.dao.QuotationDao
import com.example.cotizapp.data.local.dao.QuotationItemDao
import com.example.cotizapp.data.local.entity.QuotationEntity
import com.example.cotizapp.data.local.entity.QuotationItemEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class QuotationRepository @Inject constructor(

    private val quotationDao:
    QuotationDao,

    private val quotationItemDao:
    QuotationItemDao
) {

    suspend fun insertQuotation(
        quotation: QuotationEntity
    ): Long {

        return quotationDao.insert(
            quotation
        )
    }


    suspend fun insertQuotationItems(
        items: List<QuotationItemEntity>
    ) {

        quotationItemDao.insertAll(items)
    }

    fun getAllQuotations():
            Flow<List<QuotationEntity>> {

        return quotationDao.getAll()
    }

    fun getQuotationItems(
        quotationId: Int
    ): Flow<List<QuotationItemEntity>> {

        return quotationItemDao
            .getByQuotationId(
                quotationId
            )
    }
}