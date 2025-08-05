package com.shiv.randomstringgenerator.domain.usecase

import com.shiv.randomstringgenerator.domain.model.RandomString
import com.shiv.randomstringgenerator.domain.repository.RandomStringRepository
import kotlinx.coroutines.flow.Flow

class GetGeneratedStringsUseCase(private val repository: RandomStringRepository) {
    operator fun invoke(): Flow<List<RandomString>> = repository.getGeneratedStrings()
}