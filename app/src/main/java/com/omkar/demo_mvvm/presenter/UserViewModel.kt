package com.omkar.demo_mvvm.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.omkar.demo_mvvm.core.UiState
import com.omkar.demo_mvvm.domain.usecase.UserUseCase
import com.omkar.demo_mvvm.domain.model.UserEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val userUseCase: UserUseCase) : ViewModel() {

    private val _userUiState = MutableStateFlow<UiState<List<UserEntity>>>(UiState.Loading)
    val userUiState = _userUiState.asStateFlow()

    init {
        fetchUsers()
    }

    private fun fetchUsers() = viewModelScope.launch(Dispatchers.IO) {
        _userUiState.update { UiState.Loading }
        userUseCase().fold(onSuccess = { userData ->
            _userUiState.update { UiState.Success(userData) }
        }, onFailure = { errorRes ->
            _userUiState.update { UiState.Failure(errorRes.message ?: "") }
        })
    }

}