package com.omkar.demo_mvvm.domain.repository

import com.omkar.demo_mvvm.core.network.ApiResult
import com.omkar.demo_mvvm.domain.model.UserEntity

interface UserRepository {

    suspend fun fetchUsers() : ApiResult<List<UserEntity>>
}