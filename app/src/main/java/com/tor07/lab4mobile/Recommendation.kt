package com.tor07.lab4mobile

import androidx.annotation.StringRes

data class Place(
    val id: String,
    val categoryId: String,
    val icon: String,
    @param:StringRes val nameRes: Int,
    @param:StringRes val descriptionRes: Int,
    @param:StringRes val addressRes: Int,
)

data class PlaceCategory(
    val id: String,
    val icon: String,
    @param:StringRes val nameRes: Int,
    @param:StringRes val descriptionRes: Int,
)

object RecommendationCatalog {
    val categories = listOf(
        PlaceCategory("sights", "🏛️", R.string.category_sights, R.string.category_sights_description),
        PlaceCategory("nature", "🌳", R.string.category_nature, R.string.category_nature_description),
        PlaceCategory("culture", "🎭", R.string.category_culture, R.string.category_culture_description),
        PlaceCategory("food", "🍽️", R.string.category_food, R.string.category_food_description),
        PlaceCategory("family", "👨‍👩‍👧‍👦", R.string.category_family, R.string.category_family_description),
    )

    val places = listOf(
        Place("arms-museum", "sights", "🔫", R.string.place_arms_museum, R.string.desc_arms_museum, R.string.address_arms_museum),
        Place("mikhail-kalashnikov", "sights", "🧑‍🔬", R.string.place_kalashnikov, R.string.desc_kalashnikov, R.string.address_kalashnikov),
        Place("st-michael-cathedral", "sights", "⛪", R.string.place_cathedral, R.string.desc_cathedral, R.string.address_cathedral),
        Place("central-square", "sights", "🏙️", R.string.place_central_square, R.string.desc_central_square, R.string.address_central_square),
        Place("architects-house", "sights", "🏘️", R.string.place_architects_house, R.string.desc_architects_house, R.string.address_architects_house),

        Place("izhevsk-pond", "nature", "🌊", R.string.place_pond, R.string.desc_pond, R.string.address_pond),
        Place("summer-garden", "nature", "🌷", R.string.place_summer_garden, R.string.desc_summer_garden, R.string.address_summer_garden),
        Place("cosmonauts-park", "nature", "🌲", R.string.place_cosmonauts_park, R.string.desc_cosmonauts_park, R.string.address_cosmonauts_park),
        Place("beryozovaya-roshcha", "nature", "🍃", R.string.place_roshcha, R.string.desc_roshcha, R.string.address_roshcha),
        Place("zoo-udmurtia", "nature", "🦌", R.string.place_zoo, R.string.desc_zoo, R.string.address_zoo),

        Place("national-museum", "culture", "🏺", R.string.place_national_museum, R.string.desc_national_museum, R.string.address_national_museum),
        Place("opera-ballet", "culture", "🎼", R.string.place_opera, R.string.desc_opera, R.string.address_opera),
        Place("udmurt-drama", "culture", "🎭", R.string.place_drama, R.string.desc_drama, R.string.address_drama),
        Place("kalashnikov-museum", "culture", "🛠️", R.string.place_technical_museum, R.string.desc_technical_museum, R.string.address_technical_museum),
        Place("gubernatorsky-house", "culture", "🖼️", R.string.place_gubernatorsky, R.string.desc_gubernatorsky, R.string.address_gubernatorsky),

        Place("pasta", "food", "🍝", R.string.place_pasta, R.string.desc_pasta, R.string.address_pasta),
        Place("perepechi", "food", "🥟", R.string.place_perepechi, R.string.desc_perepechi, R.string.address_perepechi),
        Place("bryut", "food", "🥐", R.string.place_bryut, R.string.desc_bryut, R.string.address_bryut),
        Place("central-market", "food", "🍎", R.string.place_market, R.string.desc_market, R.string.address_market),
        Place("izhevsk-coffee", "food", "☕", R.string.place_coffee, R.string.desc_coffee, R.string.address_coffee),

        Place("planetarium", "family", "🚀", R.string.place_planetarium, R.string.desc_planetarium, R.string.address_planetarium),
        Place("dinosaur-park", "family", "🦕", R.string.place_dinosaur_park, R.string.desc_dinosaur_park, R.string.address_dinosaur_park),
        Place("family-circus", "family", "🎪", R.string.place_circus, R.string.desc_circus, R.string.address_circus),
        Place("puppet-theatre", "family", "🧸", R.string.place_puppet_theatre, R.string.desc_puppet_theatre, R.string.address_puppet_theatre),
        Place("gorky-park", "family", "🎠", R.string.place_gorky_park, R.string.desc_gorky_park, R.string.address_gorky_park),
    )

    fun category(id: String): PlaceCategory? = categories.firstOrNull { it.id == id }
    fun place(id: String): Place? = places.firstOrNull { it.id == id }
    fun placesIn(categoryId: String): List<Place> = places.filter { it.categoryId == categoryId }
}
