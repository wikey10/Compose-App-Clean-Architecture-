package com.app.composeapp.domain.repository

import com.app.composeapp.data.remote.dto.CreatePostRequest
import com.app.composeapp.data.remote.dto.CreatePostResponse
import com.app.composeapp.domain.model.Post

interface PostRepository {

   suspend fun getPost() : List<Post>

   suspend fun createPost(request : CreatePostRequest) : CreatePostResponse
}