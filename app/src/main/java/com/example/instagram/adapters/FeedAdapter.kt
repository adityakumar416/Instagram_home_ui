package com.example.instagram.adapters

import android.content.res.Configuration
import android.media.MediaPlayer
import android.text.Spannable
import android.text.SpannableStringBuilder
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.denzcoskun.imageslider.models.SlideModel
import com.example.instagram.R
import com.example.instagram.databinding.VideoPostItemBinding
import com.example.instagram.models.Feed

class FeedAdapter(private val feeds: List<Feed>) :
    RecyclerView.Adapter<FeedAdapter.FeedViewHolder>() {

    inner class FeedViewHolder(val binding: VideoPostItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        private var mediaPlayer: MediaPlayer? = null
        private var isExpanded = false
        var isLiked = false

        fun bind(feed: Feed) {

            val spannable = SpannableStringBuilder()
            spannable.append(feed.username)
            spannable.setSpan(
                StyleSpan(android.graphics.Typeface.BOLD),
                0,
                feed.username.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            spannable.append(" ")
            spannable.append(feed.caption)
            binding.tvUsernameCaption.text = spannable

            binding.tvUsername.text = feed.username
            binding.tvLikesInfo.text = feed.likesInfo
            binding.tvLikeCount.text = feed.likeCount.toString()
            binding.tvCommentCount.text = feed.commentCount.toString()
            binding.tvShareCount.text = feed.shareCount.toString()
            binding.tvHashtags.text = feed.hashtags.joinToString(" ")
            binding.tvSongInfo.text = feed.songInfo ?: ""

            Glide.with(binding.ivProfilePicture.context).load(feed.profileImageUrl).into(binding.ivProfilePicture)

            binding.videoView.visibility = View.GONE
            binding.imageSlider.visibility = View.GONE
            binding.tvHashtags.visibility = View.GONE
            binding.tvUsernameCaption.maxLines = 1
            binding.tvMore.text = "... more"

            showFeedMoreDetails()
            volumeListener()
            likeClickListener(feed)

            when (feed.feedType) {
                "image" -> {
                    binding.imageSlider.visibility = View.VISIBLE
                    val slideModels = feed.feedImageList.map { SlideModel(it) }
                    binding.imageSlider.setImageList(slideModels)
                    binding.ivMuteButton.visibility = View.GONE
                }

                "video" -> {
                    binding.videoView.visibility = View.VISIBLE
                    binding.ivMuteButton.visibility = View.VISIBLE
                    binding.progressBar.visibility = View.VISIBLE

                    val videoUri = feed.feedVideoList.firstOrNull()?.toUri()
                    binding.videoView.setVideoURI(videoUri)

                    binding.videoView.setOnPreparedListener { mp ->
                        mediaPlayer = mp
                        mp.isLooping = true

                        mp.setVolume(0f, 0f)

                        binding.progressBar.visibility = View.GONE
                        binding.videoView.start()
                    }

                    binding.videoView.setOnInfoListener { mp, what, extra ->
                        when (what) {
                            MediaPlayer.MEDIA_INFO_BUFFERING_START -> {
                                binding.progressBar.visibility = View.VISIBLE
                                true
                            }

                            MediaPlayer.MEDIA_INFO_BUFFERING_END -> {
                                binding.progressBar.visibility = View.GONE
                                true
                            }

                            MediaPlayer.MEDIA_INFO_VIDEO_RENDERING_START -> {
                                binding.progressBar.visibility = View.GONE
                                true
                            }

                            else -> false
                        }
                    }

                    binding.videoView.setOnErrorListener { mp, what, extra ->
                        binding.progressBar.visibility = View.GONE
                        true
                    }


                }

            }
        }

        private fun showFeedMoreDetails() {
            isExpanded = false
            binding.tvMore.setOnClickListener {
                if (isExpanded) {
                    binding.tvUsernameCaption.maxLines = 1
                    binding.tvHashtags.visibility = View.GONE
                    binding.tvMore.text = "... more"
                    isExpanded = false
                } else {
                    binding.tvUsernameCaption.maxLines = Int.MAX_VALUE
                    binding.tvHashtags.visibility = View.VISIBLE
                    binding.tvMore.text = "less"
                    isExpanded = true
                }
            }
        }

        private fun volumeListener() {
            var isMuted = true
            binding.ivMuteButton.setImageResource(R.drawable.ic_volume_off)

            binding.ivMuteButton.setOnClickListener {
                if (isMuted) {
                    mediaPlayer?.setVolume(1f, 1f)
                    binding.ivMuteButton.setImageResource(R.drawable.ic_volume_on)
                    isMuted = false
                } else {
                    mediaPlayer?.setVolume(0f, 0f)
                    binding.ivMuteButton.setImageResource(R.drawable.ic_volume_off)
                    isMuted = true
                }
            }
        }

        private fun likeClickListener(feed: Feed) {
            binding.ivLikeButton.setOnClickListener {
                if (isLiked) {
                    val currentNightMode =  binding.root.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
                    when (currentNightMode) {
                        Configuration.UI_MODE_NIGHT_YES -> {
                            binding.ivLikeButton.setImageResource(R.drawable.heart_white_icon)
                        }
                        Configuration.UI_MODE_NIGHT_NO, Configuration.UI_MODE_NIGHT_UNDEFINED -> {
                            binding.ivLikeButton.setImageResource(R.drawable.empty_hurt_icon)

                        }
                    }
                    binding.tvLikeCount.text = feed.likeCount.toString()
                    isLiked = false
                } else {
                    binding.ivLikeButton.setImageResource(R.drawable.ic_heart_filled_red)
                    binding.tvLikeCount.text = (feed.likeCount + 1).toString()
                    isLiked = true
                }
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeedViewHolder {
        val binding = VideoPostItemBinding.inflate(LayoutInflater.from(parent.context), parent, false
        )
        return FeedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FeedViewHolder, position: Int) {
        holder.bind(feeds[position])
        val currentNightMode =  holder.binding.root.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        when (currentNightMode) {
            Configuration.UI_MODE_NIGHT_YES -> {
                holder.binding.ivLikeButton.setImageResource(R.drawable.heart_white_icon)
            }
            Configuration.UI_MODE_NIGHT_NO, Configuration.UI_MODE_NIGHT_UNDEFINED -> {
                holder.binding.ivLikeButton.setImageResource(R.drawable.empty_hurt_icon)

            }
        }
    }


    override fun getItemCount(): Int {
        return feeds.size
    }
}
