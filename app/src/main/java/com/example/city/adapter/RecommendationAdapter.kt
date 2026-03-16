package com.example.city.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.city.R
import com.example.city.model.Recommendation

class RecommendationAdapter(
    private val recommendations: List<Recommendation>,
    private val onItemClick: (Recommendation) -> Unit
) : RecyclerView.Adapter<RecommendationAdapter.RecommendationViewHolder>() {

    class RecommendationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivIcon: ImageView = itemView.findViewById(R.id.ivItemIcon)
        val tvTitle: TextView = itemView.findViewById(R.id.tvItemTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvItemDescription)
        val tvCategory: TextView = itemView.findViewById(R.id.tvItemCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecommendationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recommendation, parent, false)
        return RecommendationViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecommendationViewHolder, position: Int) {
        val recommendation = recommendations[position]
        holder.ivIcon.setImageResource(recommendation.iconRes)
        holder.tvTitle.text = recommendation.title
        holder.tvDescription.text = recommendation.description
        holder.tvCategory.text = recommendation.category

        holder.itemView.setOnClickListener {
            onItemClick(recommendation)
        }
    }

    override fun getItemCount() = recommendations.size
}