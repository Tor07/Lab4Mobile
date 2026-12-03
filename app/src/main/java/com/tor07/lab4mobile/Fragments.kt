package com.tor07.lab4mobile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.core.content.edit
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

abstract class PlaceListFragment : Fragment() {
    protected abstract fun places(): List<Place>
    protected abstract fun headingRes(): Int
    protected abstract fun subheadingRes(): Int
    private var adapter: RecommendationAdapter? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View =
        inflater.inflate(R.layout.fragment_recommendations, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<TextView>(R.id.list_heading).setText(headingRes())
        view.findViewById<TextView>(R.id.list_subheading).setText(subheadingRes())
        val list = view.findViewById<RecyclerView>(R.id.recommendations_list)
        list.layoutManager = GridLayoutManager(requireContext(), resources.getInteger(R.integer.recommendation_columns))
        adapter = RecommendationAdapter(::openPlace)
        list.adapter = adapter
        updateList()
    }

    override fun onResume() {
        super.onResume()
        updateList()
    }

    private fun updateList() {
        adapter?.submitList(places())
    }

    private fun openPlace(place: Place) {
        findNavController().navigate(R.id.action_global_detailFragment, Bundle().apply { putString("placeId", place.id) })
    }
}

class HomeFragment : PlaceListFragment() {
    override fun places(): List<Place> = RecommendationCatalog.places
    override fun headingRes(): Int = R.string.home_heading
    override fun subheadingRes(): Int = R.string.home_subheading
}

class FavoritesFragment : PlaceListFragment() {
    override fun places(): List<Place> = FavoriteStore.get(requireContext())
    override fun headingRes(): Int = R.string.favorites_heading
    override fun subheadingRes(): Int = R.string.favorites_subheading
}

class CategoriesFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View =
        inflater.inflate(R.layout.fragment_categories, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<RecyclerView>(R.id.categories_list).apply {
            layoutManager = GridLayoutManager(requireContext(), resources.getInteger(R.integer.category_columns))
            adapter = CategoryAdapter { category ->
                findNavController().navigate(R.id.action_categories_to_category, Bundle().apply { putString("categoryId", category.id) })
            }
        }
    }
}

class CategoryFragment : PlaceListFragment() {
    private val categoryId: String get() = requireArguments().getString("categoryId").orEmpty()
    override fun places(): List<Place> = RecommendationCatalog.placesIn(categoryId)
    override fun headingRes(): Int = RecommendationCatalog.category(categoryId)?.nameRes ?: R.string.nav_categories
    override fun subheadingRes(): Int = RecommendationCatalog.category(categoryId)?.descriptionRes ?: R.string.home_subheading
}

class DetailFragment : Fragment() {
    private val place: Place? get() = RecommendationCatalog.place(requireArguments().getString("placeId").orEmpty())

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View =
        inflater.inflate(R.layout.fragment_detail, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val selected = place ?: return
        val context = requireContext()
        view.findViewById<TextView>(R.id.detail_icon).apply {
            text = selected.icon
            contentDescription = context.getString(selected.nameRes)
        }
        view.findViewById<TextView>(R.id.detail_category).setText(RecommendationCatalog.category(selected.categoryId)?.nameRes ?: R.string.nav_categories)
        view.findViewById<TextView>(R.id.detail_name).setText(selected.nameRes)
        view.findViewById<TextView>(R.id.detail_address).setText(selected.addressRes)
        view.findViewById<TextView>(R.id.detail_description).setText(selected.descriptionRes)
        val favoriteButton = view.findViewById<MaterialButton>(R.id.favorite_button)
        fun updateFavoriteButton() {
            favoriteButton.setText(if (FavoriteStore.contains(context, selected.id)) R.string.remove_favorite else R.string.add_favorite)
        }
        updateFavoriteButton()
        favoriteButton.setOnClickListener {
            val saved = FavoriteStore.toggle(context, selected.id)
            updateFavoriteButton()
            Snackbar.make(view, if (saved) R.string.favorite_added else R.string.favorite_removed, Snackbar.LENGTH_SHORT).show()
        }
    }
}

class AboutFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View = messageView(inflater, container, R.string.about_title, R.string.about_body, "🏙️")
}

class SettingsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View = messageView(inflater, container, R.string.settings_title, R.string.settings_body, "⚙️")
}

private fun messageView(inflater: LayoutInflater, container: ViewGroup?, titleRes: Int, bodyRes: Int, icon: String): View =
    inflater.inflate(R.layout.fragment_message, container, false).apply {
        findViewById<TextView>(R.id.message_icon).text = icon
        findViewById<TextView>(R.id.message_title).setText(titleRes)
        findViewById<TextView>(R.id.message_body).setText(bodyRes)
    }

object FavoriteStore {
    private const val PREFERENCES = "favorite_places"
    private const val KEY_IDS = "ids"

    fun contains(context: android.content.Context, id: String): Boolean = id in ids(context)

    fun get(context: android.content.Context): List<Place> {
        val saved = ids(context)
        return RecommendationCatalog.places.filter { it.id in saved }
    }

    fun toggle(context: android.content.Context, id: String): Boolean {
        val current = ids(context).toMutableSet()
        val saved = if (current.add(id)) true else {
            current.remove(id)
            false
        }
        context.getSharedPreferences(PREFERENCES, android.content.Context.MODE_PRIVATE)
            .edit { putStringSet(KEY_IDS, current) }
        return saved
    }

    private fun ids(context: android.content.Context): Set<String> =
        context.getSharedPreferences(PREFERENCES, android.content.Context.MODE_PRIVATE)
            .getStringSet(KEY_IDS, emptySet()).orEmpty()
}
