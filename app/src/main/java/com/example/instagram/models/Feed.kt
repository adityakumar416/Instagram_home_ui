package com.example.instagram.models

data class Feed(
    val feedType: String,
    val username: String,
    val profileImageUrl: String,
    val feedImageList: List<String>,
    val feedVideoList: List<String>,
    val caption: String,
    val likesInfo: String,
    val likeCount: Int,
    val shareCount: Int,
    val commentCount: Int,
    val hashtags: List<String>,
    val songInfo: String?
)
