package com.shiv.randomstringgenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shiv.randomstringgenerator.data.datasource.InMemoryCacheDataSource
import com.shiv.randomstringgenerator.data.datasource.RandomStringContentProviderDataSource
import com.shiv.randomstringgenerator.data.repository.RandomStringRepositoryImpl
import com.shiv.randomstringgenerator.domain.usecase.DeleteAllStringsUseCase
import com.shiv.randomstringgenerator.domain.usecase.DeleteStringUseCase
import com.shiv.randomstringgenerator.domain.usecase.FetchRandomStringUseCase
import com.shiv.randomstringgenerator.domain.usecase.GetGeneratedStringsUseCase
import com.shiv.randomstringgenerator.presentation.ui.RandomStringScreen
import com.shiv.randomstringgenerator.presentation.viewmodel.RandomStringViewModel
import com.shiv.randomstringgenerator.ui.theme.RandomStringGeneratorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val provider = RandomStringContentProviderDataSource(contentResolver)
        val cache = InMemoryCacheDataSource()
        val repo = RandomStringRepositoryImpl(provider, cache)

        val viewModel = RandomStringViewModel(
            fetchUseCase = FetchRandomStringUseCase(repo),
            getAllUseCase = GetGeneratedStringsUseCase(repo),
            deleteUseCase = DeleteStringUseCase(repo),
            deleteAllUseCase = DeleteAllStringsUseCase(repo)
        )

        setContent {
            MaterialTheme {
                Surface {
                    RandomStringScreen(viewModel)
                }
            }
        }
    }
}