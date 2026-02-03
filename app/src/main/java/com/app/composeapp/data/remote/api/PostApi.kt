package com.app.composeapp.data.remote.api

import com.app.composeapp.data.remote.dto.CreatePostRequest
import com.app.composeapp.data.remote.dto.CreatePostResponse
import com.app.composeapp.data.remote.dto.UserDto
import com.app.composeapp.domain.model.Post
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PostApi {

    @GET("posts")
    suspend fun getPosts() : List<UserDto>

    @POST("posts")
    suspend fun createPost(
        @Body request: CreatePostRequest
    ) : CreatePostResponse
}