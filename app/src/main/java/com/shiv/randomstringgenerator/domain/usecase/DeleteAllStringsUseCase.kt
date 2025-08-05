package com.shiv.randomstringgenerator.domain.usecase

import com.shiv.randomstringgenerator.domain.repository.RandomStringRepository

class DeleteAllStringsUseCase(private val repository: RandomStringRepository) {
    suspend operator fun invoke() = repository.deleteAllStrings()
}