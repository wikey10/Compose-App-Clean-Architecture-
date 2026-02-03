package com.app.composeapp.data.mapper

import com.app.composeapp.data.remote.dto.CreatePostResponse
import com.app.composeapp.data.remote.dto.UserDto
import com.app.composeapp.domain.model.Post

fun UserDto.toPost() : Post{
    return Post(
        id,
        title,
        body
    )
}


fun CreatePostResponse.toPost() : Post{
    return Post(
        id,
        title,
        body
    )
}