package com.tor07.lab4mobile

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.Rule
import org.junit.Test
import org.hamcrest.Matchers.allOf

class CityNavigationTest {
    @get:Rule
    val activity = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun recommendationOpensDetailsAndCanBeSavedToFavorites() {
        onView(withText(R.string.home_heading)).check(matches(isDisplayed()))
        onView(withText(R.string.place_arms_museum)).perform(click())
        onView(withText(R.string.desc_arms_museum)).check(matches(isDisplayed()))
        onView(withId(R.id.favorite_button)).perform(click())
        onView(withId(R.id.favorite_button)).check(matches(withText(R.string.remove_favorite)))
        androidx.test.espresso.Espresso.pressBack()
        onView(withId(R.id.favoritesFragment)).perform(click())
        onView(withText(R.string.place_arms_museum)).check(matches(isDisplayed()))
    }


    @Test
    fun categoriesAreReachableFromBottomNavigation() {
        onView(withId(R.id.categoriesFragment))
            .perform(click())

        onView(withId(R.id.categories_list))
            .check(matches(isDisplayed()))

        onView(
            allOf(
                withId(R.id.category_name),
                withText(R.string.category_sights)
            )
        ).check(matches(isDisplayed()))
    }

}
