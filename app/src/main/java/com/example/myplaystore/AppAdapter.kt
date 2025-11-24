package com.example.myplaystore.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myplaystore.databinding.ItemAppBinding
import com.example.myplaystore.model.AppItem

class AppAdapter(private val apps: List<AppItem>) :
    RecyclerView.Adapter<AppAdapter.AppViewHolder>() {

    inner class AppViewHolder(val binding: ItemAppBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val binding = ItemAppBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AppViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val app = apps[position]

        holder.binding.apply {
            txtAppName.text = app.name
            txtCategory.text = app.category
            txtRating.text = "⭐ ${app.rating}"

            Glide.with(imgIcon.context)
                .load(app.iconUrl)
                .into(imgIcon)
        }
    }

    override fun getItemCount(): Int = apps.size
}
