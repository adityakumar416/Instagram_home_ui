package com.example.instagram.fragments

import android.content.res.Configuration
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.instagram.R
import com.example.instagram.adapters.FeedAdapter
import com.example.instagram.adapters.StoryAdapter
import com.example.instagram.databinding.FragmentHomeBinding
import com.example.instagram.models.Feed
import com.example.instagram.models.Story

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)


        val currentNightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        when (currentNightMode) {
            Configuration.UI_MODE_NIGHT_YES -> {
                binding.instagramText.setImageResource(R.drawable.instagram_night_text)
                binding.hurtIcon.setImageResource(R.drawable.heart_white_icon)
            }
            Configuration.UI_MODE_NIGHT_NO, Configuration.UI_MODE_NIGHT_UNDEFINED -> {
                binding.instagramText.setImageResource(R.drawable.instagram_day_text)
                binding.hurtIcon.setImageResource(R.drawable.empty_hurt_icon)

            }
        }

        val stories = listOf(
            Story("You", ""),
            Story(
                "Naman",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRuNhTZJTtkR6b-ADMhmzPvVwaLuLdz273wvQ&s"
            ),
            Story(
                "Rahul",
                "https://t4.ftcdn.net/jpg/06/08/55/73/360_F_608557356_ELcD2pwQO9pduTRL30umabzgJoQn5fnd.jpg"
            ),
            Story(
                "Neha",
                "https://media.istockphoto.com/id/1437816897/photo/business-woman-manager-or-human-resources-portrait-for-career-success-company-we-are-hiring.jpg?s=612x612&w=0&k=20&c=tyLvtzutRh22j9GqSGI33Z4HpIwv9vL_MZw_xOE19NQ="
            ),
            Story(
                "Priya",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTyW2MAFrFnfa_bT1jSttLbmvfotJcqQyCCGg&s"
            ),
            Story(
                "Nitin",
                "https://cdn.prod.website-files.com/6600e1eab90de089c2d9c9cd/670ef36d12afb791357caf7e_66d7a14d53161a5e93b64817_66975dededca9e25a704ce5b_image_c2ae8641_1720669080464_1024.jpeg"
            )
        )


        val adapter = StoryAdapter(stories)
        binding.storyRecyclerView.layoutManager =
            LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
        binding.storyRecyclerView.adapter = adapter


        val feeds = listOf(
            Feed(
                feedType = "video",
                username = "shaadi_vibes",
                profileImageUrl = "https://a.storyblok.com/f/191576/1176x882/24ccb4a4e8/profile_picture_hero_after.webp",
                feedImageList = emptyList(),
                feedVideoList = listOf("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4"),
                caption = "Celebrating love 💖 Shaadi vibes on full swing!",
                likesInfo = "Liked by nilu_277 and 1,200 others",
                likeCount = 1200,
                shareCount = 50,
                commentCount = 35,
                hashtags = listOf("#wedding", "#love", "#fun", "#shaadiseason"),
                songInfo = "Arijit Singh • Oonchi Oonchi"
            ),
            Feed(
                feedType = "image",
                username = "photo_geek",
                profileImageUrl = "https://airbrush.com/_next/static/media/img-0-before.c3561456.jpg",
                feedImageList = listOf(
                    "https://images.pexels.com/photos/3094799/pexels-photo-3094799.jpeg?auto=compress&cs=tinysrgb&dpr=1&w=500",
                    "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSRYMJbiv5GmNIWRvNdVkQU65RXzBD1GexX3Q&s",
                    "https://statusneo.com/wp-content/uploads/2023/02/MicrosoftTeams-image551ad57e01403f080a9df51975ac40b6efba82553c323a742b42b1c71c1e45f1.jpg",
                    "https://cdn.pixabay.com/photo/2023/01/13/04/13/ai-generated-7715246_640.jpg"
                ),
                feedVideoList = emptyList(),
                caption = "Capturing the night vibes 🌙✨ Photography is life!",
                likesInfo = "Liked by rahul_99 and 600 others",
                likeCount = 600,
                shareCount = 15,
                commentCount = 12,
                hashtags = listOf("#photography", "#night", "#images", "#lights"),
                songInfo = "Lo-Fi • Night Vibes"
            ),
            Feed(
                feedType = "video",
                username = "code_master_aditya",
                profileImageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ1y-Sfjw5fMDjuYhHuxS-NfdV7ufE1wVg3USwty9zi6MdB-l79V8Sfr0J8Y_BrB6N6uZI&usqp=CAU",
                feedImageList = emptyList(),
                feedVideoList = listOf("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"),
                caption = "Late night coding session ☕💻 Debugging like a pro!",
                likesInfo = "Liked by rahul_99 and 800 others",
                likeCount = 800,
                shareCount = 30,
                commentCount = 12,
                hashtags = listOf("#coding", "#nightvibes", "#programmerlife"),
                songInfo = "Lo-Fi • Night Coding Beats"
            ),
            Feed(
                feedType = "video",
                username = "fun_times",
                profileImageUrl = "https://a.storyblok.com/f/191576/1176x882/24ccb4a4e8/profile_picture_hero_after.webp",
                feedImageList = emptyList(),
                feedVideoList = listOf("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
                caption = "Programming + fun = perfect combo 😎",
                likesInfo = "Liked by rahul_99 and 950 others",
                likeCount = 950,
                shareCount = 20,
                commentCount = 15,
                hashtags = listOf("#fun", "#programming", "#lifehacks"),
                songInfo = "Lo-Fi • Chill Beats"
            ),
            Feed(
                feedType = "image",
                username = "travel_lover",
                profileImageUrl = "https://images.unsplash.com/photo-1575936123452-b67c3203c357?fm=jpg&q=60&w=3000&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8aW1hZ2V8ZW58MHx8MHx8fDA%3D",
                feedImageList = listOf(
                    "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSxYXTj5380cALyZ9BMWlg_rrPgyuTch1P_wLsSExjprnjCzijAYH9oSTaRZDWaJqnct1M&usqp=CAU",
                    "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQykzoZeCE0p7LeuyHnLYCdPP2jju9d5PaMeA&s",
                    "https://thumbs.dreamstime.com/b/person-sitting-rock-lake-scenic-view-water-surrounding-nature-363670159.jpg",
                    "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRT91XwXvW9bUNER_SOA-vNYP4OJVkVfw8Kf1ol2oJJZXkvbseKwLhvqHUABZ_hIGt_6KA&usqp=CAU"
                ),
                feedVideoList = emptyList(),
                caption = "Exploring Manali 🏔️ Breathtaking views and unforgettable memories!",
                likesInfo = "Liked by explorer_21 and 1,500 others",
                likeCount = 1500,
                shareCount = 100,
                commentCount = 45,
                hashtags = listOf("#manali", "#travel", "#mountains", "#wanderlust"),
                songInfo = "Relaxing • Travel Tunes"
            )
        )



        val feedAdapter = FeedAdapter(feeds)
        binding.feedsRecyclerView.layoutManager =
            LinearLayoutManager(activity, LinearLayoutManager.VERTICAL, false)
        binding.feedsRecyclerView.adapter = feedAdapter


        return binding.root
    }



}