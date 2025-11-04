package com.yoga.post5

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.yoga.post5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), PostAdapter.OnPostItemClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: PostAdapter
    // Tambahkan adapter untuk story
    private lateinit var storyAdapter: StoryAdapter

    private val postViewModel: PostViewModel by viewModels {
        PostViewModelFactory((application as PostApplication).database.postDao())
    }

    private val activityLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            Toast.makeText(this, "Operasi berhasil", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        setupRecyclerViews()

        postViewModel.allPosts.observe(this, Observer { posts ->
            posts?.let { postAdapter.updateData(it) }
        })


        binding.fabAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            activityLauncher.launch(intent)
        }
    }

    private fun setupRecyclerViews() {

        postAdapter = PostAdapter(emptyList(), this)
        binding.rvPosts.apply {
            adapter = postAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }


        val dummyStories = listOf(
            Story("yoga", ""), Story("budi", ""), Story("citra", ""),
            Story("dina", ""), Story("eko", ""), Story("fani", ""),
            Story("gita", ""), Story("hana", "")
        )
        storyAdapter = StoryAdapter(dummyStories)
        binding.rvStories.apply {
            adapter = storyAdapter
            layoutManager = LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)
        }
    }

    // ... (sisa kode onMenuClick, editPost, deletePost tidak perlu diubah) ...
    override fun onMenuClick(post: Post, view: View) {
        val popup = PopupMenu(this, view)
        popup.menuInflater.inflate(R.menu.post_menu, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.menu_edit -> {
                    editPost(post)
                    true
                }
                R.id.menu_delete -> {
                    deletePost(post)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun editPost(post: Post) {
        val intent = Intent(this, AddPostActivity::class.java).apply {
            putExtra("POST_ID_EXTRA", post.id)
        }
        activityLauncher.launch(intent)
    }

    private fun deletePost(post: Post) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Postingan")
            .setMessage("Apakah Anda yakin ingin menghapus postingan ini?")
            .setPositiveButton("Hapus") { _, _ ->
                postViewModel.delete(post)
                Toast.makeText(this, "Postingan dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
