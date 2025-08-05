package com.shiv.randomstringgenerator.data.datasource

import com.shiv.randomstringgenerator.domain.model.RandomString
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class InMemoryCacheDataSource {
    private val _cache = MutableStateFlow<List<RandomString>>(emptyList())
    val cache: Flow<List<RandomString>> get() = _cache

    fun addString(item: RandomString) {
        _cache.update { it + item }
    }

    fun deleteItem(item: RandomString) {
        _cache.update { it.filterNot { it == item } }
    }

    fun clearAll() {
        _cache.value = emptyList()
    }
}