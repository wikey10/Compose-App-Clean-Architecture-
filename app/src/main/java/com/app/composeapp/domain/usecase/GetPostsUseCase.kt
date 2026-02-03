package com.app.composeapp.domain.usecase

import com.app.composeapp.domain.model.Post
import com.app.composeapp.domain.repository.PostRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val repository: PostRepository
) {

   suspend fun execute() : List<Post>{
        return repository.getPost()
    }

}