package com.omkar.demo_mvvm.core.di

import com.omkar.demo_mvvm.data.remote.repository.UserRepositoryImpl
import com.omkar.demo_mvvm.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository
}