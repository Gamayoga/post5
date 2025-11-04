package com.yoga.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import de.hdodenhof.circleimageview.CircleImageView


data class Story(val username: String, val imageUrl: String)

class StoryAdapter(private val storyList: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {


    inner class StoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivStoryProfile: CircleImageView = view.findViewById(R.id.ivStoryProfile)
        val tvStoryUsername: TextView = view.findViewById(R.id.tvStoryUsername)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_story, parent, false)
        return StoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val story = storyList[position]
        holder.tvStoryUsername.text = story.username

        val context = holder.itemView.context


        Glide.with(context)
            .load("https://picsum.photos/200/200?random=${position + 1}") // URL gambar acak
            .placeholder(R.drawable.ic_launcher_background) // Gambar sementara saat loading
            .into(holder.ivStoryProfile)
    }

    override fun getItemCount(): Int = storyList.size
}
