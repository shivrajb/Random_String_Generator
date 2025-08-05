package com.shiv.randomstringgenerator.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shiv.randomstringgenerator.domain.model.RandomString
import com.shiv.randomstringgenerator.presentation.viewmodel.RandomStringViewModel

@Composable
fun RandomStringScreen(viewModel: RandomStringViewModel) {
    val state by viewModel.uiState.collectAsState()
    var input by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Length") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                input.toIntOrNull()?.let(viewModel::fetchRandomString)
            }) {
                Text("Generate")
            }
        }

        if (state.isLoading) {
            LinearProgressIndicator(Modifier.fillMaxWidth().padding(vertical = 8.dp))
        }

        state.errorMessage?.let {
            Text("Error: $it", color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(state.strings) { item ->
                RandomStringItem(item) { viewModel.deleteString(it) }
            }
        }

        Button(
            onClick = { viewModel.deleteAllStrings() },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("Delete All")
        }
    }
}

@Composable
fun RandomStringItem(item: RandomString, onDelete: (RandomString) -> Unit) {
    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Value: ${item.value}")
            Text("Length: ${item.length}")
            Text("Created: ${item.created}")
            Button(
                onClick = { onDelete(item) },
                modifier = Modifier.align(Alignment.End).padding(top = 8.dp)
            ) {
                Text("Delete")
            }
        }
    }
}