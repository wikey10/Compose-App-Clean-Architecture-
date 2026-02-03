package com.app.composeapp.data.repository

import com.app.composeapp.domain.model.Post
import com.app.composeapp.domain.repository.PostRepository

//class FakeRepository : PostRepository {
//
//    private val posts = mutableListOf(
//        Post(1,"First","Clean Architecture"),
//        Post(2,"Second","Step by Step"),
//        Post(3,"Third","No confusion now"),
//    )
//
//
//    override fun getPost(): List<Post> {
//        return posts
//    }
//
//    override fun createPost(title: String, body: String): Post {
//        val newPosts = Post(
//            id = posts.size+1,
//            title,
//            body
//        )
//        posts.add(newPosts)
//        return newPosts
//    }
//}