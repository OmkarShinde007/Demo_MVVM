package com.omkar.demo_mvvm.domain.usecase

import com.omkar.demo_mvvm.core.network.ApiResult
import com.omkar.demo_mvvm.domain.model.UserEntity
import com.omkar.demo_mvvm.domain.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UserUseCase @Inject constructor(private val userRepository: UserRepository) {

    suspend operator fun invoke(): Result<List<UserEntity>> {
        return when (val response = userRepository.fetchUsers()) {
            is ApiResult.Success -> {
                Result.success(response.data)
            }

            is ApiResult.Failure -> {
                Result.failure(Throwable(response.errorMessage))
            }
        }
    }

}