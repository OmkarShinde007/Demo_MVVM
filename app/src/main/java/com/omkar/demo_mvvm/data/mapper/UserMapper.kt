package com.omkar.demo_mvvm.data.mapper

import com.omkar.demo_mvvm.data.remote.dto.UserDTO
import com.omkar.demo_mvvm.domain.model.UserEntity


fun UserDTO.toEntity(): UserEntity {
    return UserEntity(
        id = id, name = name, userName = username, street = address.street
    )
}