package com.omkar.demo_mvvm

import app.cash.turbine.test
import com.omkar.demo_mvvm.core.UiState
import com.omkar.demo_mvvm.domain.model.UserEntity
import com.omkar.demo_mvvm.domain.usecase.UserUseCase
import com.omkar.demo_mvvm.presenter.UserViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class UserViewModelTest {

    lateinit var viewModel: UserViewModel

    val userUseCase: UserUseCase = mock()

    @Test
    fun `when use cases return success data then ui state should success`() = runTest {
        val result = Result.success<List<UserEntity>>(
            listOf(
                UserEntity(
                    id = 1, name = "Omkar", userName = "Test", street = "Pune"
                )
            )
        )
        whenever(userUseCase()).thenReturn(result)
        val expectedResult = UiState.Success(
            listOf(
                UserEntity(
                    id = 1, name = "Omkar", userName = "Test", street = "Pune"
                )
            )
        )
        viewModel = UserViewModel(userUseCase)
        viewModel.userUiState.test {
            val loadingState = awaitItem()
            Assert.assertEquals(expectedResult, loadingState)
        }
    }
}