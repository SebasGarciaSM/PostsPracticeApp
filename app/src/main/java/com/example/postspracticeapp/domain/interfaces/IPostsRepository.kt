package com.example.postspracticeapp.domain.interfaces

import com.example.postspracticeapp.domain.models.Post

interface IPostsRepository {
    suspend fun getPosts(): List<Post>
}