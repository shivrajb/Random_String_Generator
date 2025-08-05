package com.shiv.randomstringgenerator.domain.usecase

import com.shiv.randomstringgenerator.domain.model.RandomString
import com.shiv.randomstringgenerator.domain.repository.RandomStringRepository


class FetchRandomStringUseCase(private val repository: RandomStringRepository) {
    suspend operator fun invoke(length: Int): Result<RandomString> {
        return repository.fetchRandomString(length)
    }
}