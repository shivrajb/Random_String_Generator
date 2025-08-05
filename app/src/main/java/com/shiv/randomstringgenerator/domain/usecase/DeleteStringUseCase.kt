package com.shiv.randomstringgenerator.domain.usecase

import com.shiv.randomstringgenerator.domain.model.RandomString
import com.shiv.randomstringgenerator.domain.repository.RandomStringRepository

class DeleteStringUseCase(private val repository: RandomStringRepository) {
    suspend operator fun invoke(item: RandomString) = repository.deleteString(item)
}