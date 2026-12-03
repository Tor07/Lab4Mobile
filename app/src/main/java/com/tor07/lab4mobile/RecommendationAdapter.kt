package com.tor07.lab4mobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class RecommendationAdapter(
    private val onPlaceClick: (Place) -> Unit,
) : ListAdapter<Place, RecommendationAdapter.PlaceViewHolder>(PLACE_DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaceViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_recommendation, parent, false)
        return PlaceViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlaceViewHolder, position: Int) = holder.bind(getItem(position))

    inner class PlaceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val icon: TextView = itemView.findViewById(R.id.place_icon)
        private val title: TextView = itemView.findViewById(R.id.place_title)
        private val description: TextView = itemView.findViewById(R.id.place_description)

        fun bind(place: Place) {
            icon.text = place.icon
            icon.contentDescription = itemView.context.getString(place.nameRes)
            title.setText(place.nameRes)
            description.setText(place.descriptionRes)
            itemView.setOnClickListener { onPlaceClick(place) }
            itemView.contentDescription = itemView.context.getString(R.string.open_place_accessibility, itemView.context.getString(place.nameRes))
        }
    }

    private companion object {
        val PLACE_DIFF = object : DiffUtil.ItemCallback<Place>() {
            override fun areItemsTheSame(oldItem: Place, newItem: Place): Boolean = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Place, newItem: Place): Boolean = oldItem == newItem
        }
    }
}

class CategoryAdapter(
    private val onCategoryClick: (PlaceCategory) -> Unit,
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) = holder.bind(RecommendationCatalog.categories[position])
    override fun getItemCount(): Int = RecommendationCatalog.categories.size

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val icon: TextView = itemView.findViewById(R.id.category_icon)
        private val name: TextView = itemView.findViewById(R.id.category_name)
        private val count: TextView = itemView.findViewById(R.id.category_count)

        fun bind(category: PlaceCategory) {
            icon.text = category.icon
            name.setText(category.nameRes)
            count.text = itemView.resources.getQuantityString(R.plurals.recommendation_count, RecommendationCatalog.placesIn(category.id).size, RecommendationCatalog.placesIn(category.id).size)
            itemView.setOnClickListener { onCategoryClick(category) }
        }
    }
}
