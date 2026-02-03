package com.app.composeapp.data.repository

import com.app.composeapp.data.mapper.toPost
import com.app.composeapp.data.remote.api.PostApi
import com.app.composeapp.data.remote.dto.CreatePostRequest
import com.app.composeapp.data.remote.dto.CreatePostResponse
import com.app.composeapp.domain.model.Post
import com.app.composeapp.domain.repository.PostRepository
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val api : PostApi
) : PostRepository{

    override suspend fun getPost(): List<Post> {
        return api.getPosts().map { it.toPost() }
    }

    override suspend fun createPost(
        request: CreatePostRequest
    ): CreatePostResponse {
        return api.createPost(request)
    }

}