package com.example.postspracticeapp.data.repositories_impl

import com.example.postspracticeapp.data.services.PostsApiService
import com.example.postspracticeapp.domain.interfaces.PostsRepository
import com.example.postspracticeapp.domain.models.Post

class PostsRepositoryImpl(private val api: PostsApiService) : PostsRepository {
    override suspend fun getPosts(): List<Post> {
        val response = mutableListOf<Post>()
        return try {
            val data = api.getPosts()
            if (data.isSuccessful) {
                val results = data.body()
                results?.let {
                    it.filter { post ->
                        response.add(
                            Post(
                                id = post.id,
                                body = post.body,
                                title = post.title,
                                userId = post.userId,
                            )
                        )
                    }
                }
            }

            response
        } catch (e: Exception) {
            throw Exception(e)
        }
    }
}