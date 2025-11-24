package com.example.myplaystore

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myplaystore.databinding.ActivityMainBinding
import com.example.myplaystore.model.AppItem
import com.example.myplaystore.model.Category
import com.example.myplaystore.adapter.CategoryAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCategoryList()
    }

    private fun setupCategoryList() {
        val categories = listOf(
            Category(
                "Recommended for you",
                listOf(
                    AppItem("Netflix", "Entertainment", 4.5, "https://i.imgur.com/cC9Uo7X.png"),
                    AppItem("Spotify", "Music", 4.7, "https://i.imgur.com/yC8yz9k.png"),
                    AppItem("Facebook", "Social", 4.2, "https://i.imgur.com/DvpvklR.png")
                )
            ),
            Category(
                "Popular apps",
                listOf(
                    AppItem("TikTok", "Video", 4.3, "https://i.imgur.com/G0YwM1F.png"),
                    AppItem("Instagram", "Social", 4.6, "https://i.imgur.com/8tP3xvT.png"),
                    AppItem("YouTube", "Video", 4.8, "https://i.imgur.com/J5LVHEL.png")
                )
            )
        )

        categoryAdapter = CategoryAdapter(categories)

        binding.rvCategoryList.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = categoryAdapter
        }
    }
}
