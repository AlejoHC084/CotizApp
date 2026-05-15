package com.example.cotizapp.data.repository

import com.example.cotizapp.data.local.dao.CategoryDao
import com.example.cotizapp.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepository @Inject constructor(

    private val categoryDao: CategoryDao
) {

    suspend fun insert(
        category: CategoryEntity
    ) {

        categoryDao.insert(category)
    }

    suspend fun update(
        category: CategoryEntity
    ) {

        categoryDao.update(category)
    }

    suspend fun delete(
        category: CategoryEntity
    ) {

        categoryDao.delete(category)
    }

    fun getAll(): Flow<List<CategoryEntity>> {

        return categoryDao.getAll()
    }
}