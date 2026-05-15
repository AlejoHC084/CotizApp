package com.example.cotizapp.di

import android.content.Context
import androidx.room.Room
import com.example.cotizapp.data.local.dao.CategoryDao
import com.example.cotizapp.data.local.dao.ItemDao
import com.example.cotizapp.data.local.dao.QuotationDao
import com.example.cotizapp.data.local.dao.QuotationItemDao
import com.example.cotizapp.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(
    SingletonComponent::class
)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(

        @ApplicationContext
        context: Context
    ): AppDatabase {

        return Room.databaseBuilder(

            context,

            AppDatabase::class.java,

            "cotizapp_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideCategoryDao(
        database: AppDatabase
    ): CategoryDao {

        return database.categoryDao()
    }

    @Provides
    fun provideItemDao(
        database: AppDatabase
    ): ItemDao {

        return database.itemDao()
    }

    @Provides
    fun provideQuotationDao(
        database: AppDatabase
    ): QuotationDao {

        return database.quotationDao()
    }

    @Provides
    fun provideQuotationItemDao(
        database: AppDatabase
    ): QuotationItemDao {

        return database.quotationItemDao()
    }
}