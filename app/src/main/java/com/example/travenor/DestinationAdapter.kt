package com.example.travenor

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DestinationAdapter(
    private val items: List<DestinationItem>,
    private val onItemClick: (DestinationItem) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.DestViewHolder>() {

    inner class DestViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val ivImage: ImageView = view.findViewById(R.id.ivDestination)
        private val tvTitle: TextView = view.findViewById(R.id.tvDestTitle)
        private val tvRating: TextView = view.findViewById(R.id.tvDestRating)
        private val tvLocation: TextView = view.findViewById(R.id.tvDestLocation)

        fun bind(item: DestinationItem) {
            ivImage.setImageResource(item.imageResId)
            tvTitle.text = item.title
            tvRating.text = item.rating
            tvLocation.text = item.location
            itemView.setOnClickListener { onItemClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_destination, parent, false)
        return DestViewHolder(view)
    }

    override fun onBindViewHolder(holder: DestViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}