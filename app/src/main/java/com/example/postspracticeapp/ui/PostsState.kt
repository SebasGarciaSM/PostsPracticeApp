package com.example.postspracticeapp.ui

import com.example.postspracticeapp.domain.models.Post

sealed class PostsState {
    data object Loading : PostsState()
    data class Success(val data: List<Post>) : PostsState()
    data class Error(val message: String) : PostsState()
}