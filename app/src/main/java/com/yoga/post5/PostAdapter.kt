package com.yoga.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import de.hdodenhof.circleimageview.CircleImageView

class PostAdapter(
    private var postList: List<Post>,
    private val listener: OnPostItemClickListener
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {


    interface OnPostItemClickListener {
        fun onMenuClick(post: Post, view: View)
    }


    inner class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPost: ImageView = view.findViewById(R.id.imgPost)
        val tvNama: TextView = view.findViewById(R.id.tvNama)
        val tvCaption: TextView = view.findViewById(R.id.tvCaption)
        val ivMenu: ImageView = view.findViewById(R.id.ivMenu)

        val ivProfile: CircleImageView = view.findViewById(R.id.ivProfile)


        init {
            ivMenu.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    listener.onMenuClick(postList[position], it)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun getItemCount(): Int = postList.size

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        holder.tvNama.text = post.username
        holder.tvCaption.text = post.caption

        val context = holder.itemView.context


        Glide.with(context)
            .load(post.imageUri)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .into(holder.imgPost)


        Glide.with(context)
            .load("https://picsum.photos/200/200?random=${post.id}") // URL gambar acak
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.ivProfile)
    }


    fun updateData(newList: List<Post>) {
        postList = newList
        notifyDataSetChanged()
    }
}
