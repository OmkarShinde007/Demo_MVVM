package com.omkar.demo_mvvm.data.remote.repository

import com.google.gson.Gson
import com.omkar.demo_mvvm.core.network.ApiResult
import com.omkar.demo_mvvm.data.mapper.toEntity
import com.omkar.demo_mvvm.data.remote.UserService
import com.omkar.demo_mvvm.data.remote.dto.APIError
import com.omkar.demo_mvvm.domain.model.UserEntity
import com.omkar.demo_mvvm.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(private val userService: UserService) :
    UserRepository {

    override suspend fun fetchUsers(): ApiResult<List<UserEntity>> {
        return try {
            val response = userService.fetchUsers()

            if (response.isSuccessful) {
                val mapData = response.body()?.map { user ->
                    user.toEntity()
                } ?: emptyList()
                ApiResult.Success(mapData)
            } else {
                val error = response.errorBody()?.string()

                val mapError = Gson().fromJson(error, APIError::class.java).message
                ApiResult.Failure(mapError)
            }

        } catch (e: Exception) {
            ApiResult.Failure(e.message ?: "Something went wrong")
        }


    }
}