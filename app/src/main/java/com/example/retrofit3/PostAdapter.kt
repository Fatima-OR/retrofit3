package com.example.retrofit3

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofit3.databinding.ItemPostBinding

class PostAdapter(
    private var posts: MutableList<Post>,
    private val onDeleteClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(val binding: ItemPostBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.binding.tvTitle.text = post.title
        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(post)
        }
    }

    override fun getItemCount(): Int = posts.size

    fun removePost(post: Post) {
        val index = posts.indexOf(post)
        if (index != -1) {
            posts.removeAt(index)
            notifyItemRemoved(index)
        }
    }
    
    fun setPosts(newPosts: List<Post>) {
        posts.clear()
        posts.addAll(newPosts)
        notifyDataSetChanged()
    }
}