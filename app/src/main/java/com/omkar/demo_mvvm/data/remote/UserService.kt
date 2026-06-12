package com.omkar.demo_mvvm.data.remote

import com.omkar.demo_mvvm.data.remote.dto.UserDTO
import retrofit2.Response
import retrofit2.http.GET

interface UserService {

    @GET("users")
    suspend fun fetchUsers() : Response<List<UserDTO>>
}