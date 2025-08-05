package com.shiv.randomstringgenerator.domain.repository

import com.shiv.randomstringgenerator.domain.model.RandomString
import kotlinx.coroutines.flow.Flow

interface RandomStringRepository {
    suspend fun fetchRandomString(length: Int): Result<RandomString>
    fun getGeneratedStrings(): Flow<List<RandomString>>
    suspend fun deleteString(item: RandomString)
    suspend fun deleteAllStrings()
}