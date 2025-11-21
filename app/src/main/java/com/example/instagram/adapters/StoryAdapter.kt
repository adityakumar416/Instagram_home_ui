package com.example.instagram.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.instagram.R
import com.example.instagram.databinding.MyStoryItemBinding
import com.example.instagram.models.Story

class StoryAdapter(
    private val stories: List<Story>
) : RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    class StoryViewHolder(val binding: MyStoryItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val binding = MyStoryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val item = stories[position]

        if (position == 0) {
            holder.binding.ivAddStory.visibility = View.VISIBLE
            holder.binding.storyOutline.visibility = View.GONE
            holder.binding.tvStoryUsername.text = "Your story"
            Glide.with(holder.binding.ivStoryProfile.context)
                .load(R.drawable.my_profile_image)
                .circleCrop()
                .into(holder.binding.ivStoryProfile)
        } else {
            holder.binding.ivAddStory.visibility = View.GONE
            holder.binding.storyOutline.visibility = View.VISIBLE
            holder.binding.tvStoryUsername.text = item.username
            Glide.with(holder.binding.ivStoryProfile.context)
                .load(item.profileImageUrl)
                .circleCrop()
                .into(holder.binding.ivStoryProfile)
        }
    }

    override fun getItemCount(): Int {
        return stories.size
    }
}
