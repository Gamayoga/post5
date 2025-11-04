package com.yoga.post5

import androidx.lifecycle.*
import kotlinx.coroutines.launch


class PostViewModel(private val dao: PostDao) : ViewModel() {


    val allPosts: LiveData<List<Post>> = dao.getAllPosts().asLiveData()


    fun getPostById(id: Int): LiveData<Post?> {
        return dao.getPostById(id).asLiveData()
    }


    fun insert(post: Post) = viewModelScope.launch {
        dao.insertPost(post)
    }


    fun update(post: Post) = viewModelScope.launch {
        dao.updatePost(post)
    }


    fun delete(post: Post) = viewModelScope.launch {
        dao.deletePost(post)
    }
}


class PostViewModelFactory(private val dao: PostDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PostViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PostViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
