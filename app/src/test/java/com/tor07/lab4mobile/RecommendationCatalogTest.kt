package com.tor07.lab4mobile

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RecommendationCatalogTest {
    @Test
    fun everyCategoryHasAtLeastFiveRecommendations() {
        assertEquals(5, RecommendationCatalog.categories.size)
        RecommendationCatalog.categories.forEach { category ->
            assertTrue("${category.id} has fewer than five places", RecommendationCatalog.placesIn(category.id).size >= 5)
        }
    }

    @Test
    fun everyPlaceHasAUniqueIdAndValidCategory() {
        assertEquals(RecommendationCatalog.places.size, RecommendationCatalog.places.map { it.id }.toSet().size)
        RecommendationCatalog.places.forEach { place ->
            assertNotNull("${place.id} has no category", RecommendationCatalog.category(place.categoryId))
            assertTrue(place.nameRes != 0)
            assertTrue(place.descriptionRes != 0)
            assertTrue(place.addressRes != 0)
        }
    }

    @Test
    fun categoryLookupReturnsOnlyPlacesFromThatCategory() {
        RecommendationCatalog.categories.forEach { category ->
            assertTrue(RecommendationCatalog.placesIn(category.id).all { it.categoryId == category.id })
        }
    }
}
