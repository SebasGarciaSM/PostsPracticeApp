package com.example.postspracticeapp.domain.models

import com.google.gson.annotations.SerializedName

data class Post(
    val body: String?,
    val id: Int?,
    val title: String?,
    val userId: Int?
)
