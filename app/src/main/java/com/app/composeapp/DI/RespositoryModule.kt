package com.app.composeapp.DI

import com.app.composeapp.data.repository.PostRepositoryImpl
import com.app.composeapp.domain.repository.PostRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule{

    @Binds
    abstract fun bindRepository(
        impl: PostRepositoryImpl
    ) : PostRepository
}