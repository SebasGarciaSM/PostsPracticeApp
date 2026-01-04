package com.example.postspracticeapp.di.modules

import com.example.postspracticeapp.data.repositories_impl.PostsRepositoryImpl
import com.example.postspracticeapp.domain.interfaces.IPostsRepository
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
    abstract fun bindPostsRepository(impl: PostsRepositoryImpl): IPostsRepository
}