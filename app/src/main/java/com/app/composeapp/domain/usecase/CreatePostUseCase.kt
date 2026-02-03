package com.app.composeapp.domain.usecase

import com.app.composeapp.data.remote.dto.CreatePostRequest
import com.app.composeapp.data.remote.dto.CreatePostResponse
import com.app.composeapp.domain.model.Post
import com.app.composeapp.domain.repository.PostRepository
import retrofit2.http.Body
import javax.inject.Inject

class CreatePostUseCase @Inject constructor (
    private val repository: PostRepository
) {

   suspend fun execute(request: CreatePostRequest): CreatePostResponse {
       return repository.createPost(request)
    }

}