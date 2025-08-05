package com.shiv.randomstringgenerator.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.shiv.randomstringgenerator.data.datasource.InMemoryCacheDataSource
import com.shiv.randomstringgenerator.data.datasource.RandomStringContentProviderDataSource
import com.shiv.randomstringgenerator.domain.model.RandomString
import com.shiv.randomstringgenerator.domain.repository.RandomStringRepository
import kotlinx.coroutines.flow.Flow

class RandomStringRepositoryImpl(
    private val providerDataSource: RandomStringContentProviderDataSource,
    private val cacheDataSource: InMemoryCacheDataSource
) : RandomStringRepository {
    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun fetchRandomString(length: Int): Result<RandomString> {
        val result = providerDataSource.getRandomString(length)
        result.getOrNull()?.let { cacheDataSource.addString(it) }
        return result
    }

    override fun getGeneratedStrings(): Flow<List<RandomString>> = cacheDataSource.cache

    override suspend fun deleteString(item: RandomString) = cacheDataSource.deleteItem(item)

    override suspend fun deleteAllStrings() = cacheDataSource.clearAll()
}