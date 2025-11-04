package com.yoga.post5

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update



@Dao
interface PostDao {
    @Query("SELECT * FROM post_table WHERE id = :id")
    fun getPostById(id: Int): Flow<Post?>

    @Query("SELECT * FROM post_table ORDER BY id ASC")
    fun getAllPosts(): Flow<List<Post>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPost(post: Post)

    @Update
    suspend fun updatePost(post: Post)

    // 👇 ADD THIS FUNCTION
    @Delete
    suspend fun deletePost(post: Post)
}

