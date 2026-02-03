package com.app.composeapp.data.remote.dto

data class CreatePostRequest(
    val title: String,
    val body: String,
    val userId: Int
)
