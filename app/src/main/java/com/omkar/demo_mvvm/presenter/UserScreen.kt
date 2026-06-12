package com.omkar.demo_mvvm.presenter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.omkar.demo_mvvm.core.UiState
import com.omkar.demo_mvvm.domain.model.UserEntity

@Composable
fun UserScreen(viewModel: UserViewModel = hiltViewModel()) {

    val userState by viewModel.userUiState.collectAsStateWithLifecycle()

    when (val userResult = userState) {
        is UiState.Loading -> {
            LoadingContent()
        }

        is UiState.Success -> {
            UserContent(userResult.result)
        }

        is UiState.Failure -> {
            ErrorContent(userResult.errorMessage)
        }
    }

}

@Composable
fun UserContent(result: List<UserEntity>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 100.dp)
    ) {

        items(result, key = { it.id }) { user ->

            Column {
                Text(user.name)
                Text(user.userName)
                Text(user.street)
                HorizontalDivider()
            }

        }


    }
}

@Composable
fun LoadingContent() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorContent(error: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(error)
    }
}