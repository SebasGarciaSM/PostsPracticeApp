package com.example.postspracticeapp.data.services

import com.example.postspracticeapp.data.models.PostsApi
import retrofit2.Response
import retrofit2.http.GET

interface PostsApiService {
    @GET("posts")
    suspend fun getPosts(): Response<PostsApi>
}