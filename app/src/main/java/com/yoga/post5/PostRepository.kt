package com.yoga.post5

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import kotlinx.coroutines.flow.Flow


class PostRepository(private val postDao: PostDao) {


    val allPosts: Flow<List<Post>> = postDao.getAllPosts()


    suspend fun insert(post: Post) {
        postDao.insertPost(post)
    }


    suspend fun update(post: Post) {
        postDao.updatePost(post)
    }


    suspend fun delete(post: Post) {
        postDao.deletePost(post)
    }
}
