package com.yoga.post5

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.yoga.post5.databinding.ActivityAddPostBinding

class AddPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPostBinding
    private var currentImageUri: Uri? = null
    private var currentPost: Post? = null

    private val postViewModel: PostViewModel by viewModels {
        PostViewModelFactory((application as PostApplication).database.postDao())
    }

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            currentImageUri = it
            Glide.with(this).load(it).into(binding.imgPreview)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val postId = intent.getIntExtra("POST_ID_EXTRA", -1)

        if (postId == -1) {
            // Mode Buat Postingan Baru
            title = "Buat Postingan Baru"
        } else {
            // Mode Edit Postingan
            title = "Edit Postingan"
            postViewModel.getPostById(postId).observe(this) { post ->
                post?.let {
                    currentPost = it
                    binding.etUsername.setText(it.username)
                    binding.etCaption.setText(it.caption)
                    currentImageUri = Uri.parse(it.imageUri)
                    Glide.with(this).load(currentImageUri).into(binding.imgPreview)
                }
            }
        }

        binding.imgPreview.setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        binding.btnPost.setOnClickListener {
            savePost()
        }
    }

    private fun savePost() {
        val username = binding.etUsername.text.toString().trim()
        val caption = binding.etCaption.text.toString().trim()

        if (username.isEmpty() || caption.isEmpty() || currentImageUri == null) {
            Toast.makeText(this, "Username, caption, dan gambar tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        val postToSave = currentPost?.copy(
            username = username,
            caption = caption,
            imageUri = currentImageUri.toString()
        ) ?: Post(
            username = username,
            caption = caption,
            imageUri = currentImageUri.toString()
        )

        if (currentPost == null) {
            postViewModel.insert(postToSave)
        } else {
            postViewModel.update(postToSave)
        }

        setResult(Activity.RESULT_OK)
        finish()
    }
}
