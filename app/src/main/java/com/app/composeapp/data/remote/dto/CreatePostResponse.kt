package com.app.composeapp.data.remote.dto

data class CreatePostResponse(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)
