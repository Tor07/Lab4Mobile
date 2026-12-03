package com.tor07.lab4mobile

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var navController: NavController
    private lateinit var drawer: DrawerLayout
    private lateinit var drawerNavigation: NavigationView
    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val root = findViewById<android.view.View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        drawer = findViewById(R.id.drawer_layout)
        drawerNavigation = findViewById(R.id.navigation_drawer)
        bottomNavigation = findViewById(R.id.bottom_navigation)
        val navHost = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHost.navController

        appBarConfiguration = AppBarConfiguration(
            setOf(R.id.homeFragment, R.id.categoriesFragment, R.id.favoritesFragment, R.id.categoryFragment),
            drawer,
        )
        NavigationUI.setupWithNavController(findViewById<MaterialToolbar>(R.id.toolbar), navController, appBarConfiguration)
        NavigationUI.setupWithNavController(bottomNavigation, navController)

        drawerNavigation.setNavigationItemSelectedListener { item ->
            val categoryId = DRAWER_CATEGORY_IDS[item.itemId]
            val handled = when {
                categoryId != null -> {
                    navController.navigate(R.id.categoryFragment, Bundle().apply { putString("categoryId", categoryId) })
                    true
                }
                item.itemId == R.id.aboutFragment || item.itemId == R.id.settingsFragment -> {
                    navController.navigate(item.itemId)
                    true
                }
                else -> false
            }
            if (handled) drawer.closeDrawers()
            handled
        }

        navController.addOnDestinationChangedListener { _, destination, arguments ->
            bottomNavigation.visibility = if (destination.id in ROOT_DESTINATIONS) android.view.View.VISIBLE else android.view.View.GONE
            val selectedDrawerItem = when (destination.id) {
                R.id.categoryFragment -> CATEGORY_DRAWER_ITEMS[arguments?.getString("categoryId")]
                R.id.aboutFragment -> R.id.aboutFragment
                R.id.settingsFragment -> R.id.settingsFragment
                else -> null
            }
            selectedDrawerItem?.let(drawerNavigation::setCheckedItem)
                ?: drawerNavigation.menu.setGroupCheckable(R.id.drawer_categories, true, false).also {
                    CATEGORY_DRAWER_ITEMS.values.forEach { id -> drawerNavigation.menu.findItem(id).isChecked = false }
                    drawerNavigation.menu.setGroupCheckable(R.id.drawer_categories, true, true)
                }
        }

        if (savedInstanceState != null) {
            savedInstanceState.getInt(KEY_DRAWER_SELECTION, 0).takeIf { it != 0 }?.let(drawerNavigation::setCheckedItem)
        }
    }

    override fun onSupportNavigateUp(): Boolean = NavigationUI.navigateUp(navController, appBarConfiguration) || super.onSupportNavigateUp()

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_DRAWER_SELECTION, drawerNavigation.checkedItem?.itemId ?: 0)
        super.onSaveInstanceState(outState)
    }

    companion object {
        private const val KEY_DRAWER_SELECTION = "drawer_selection"
        private val ROOT_DESTINATIONS = setOf(R.id.homeFragment, R.id.categoriesFragment, R.id.favoritesFragment, R.id.categoryFragment)
        private val DRAWER_CATEGORY_IDS = mapOf(
            R.id.drawer_sights to "sights",
            R.id.drawer_nature to "nature",
            R.id.drawer_culture to "culture",
            R.id.drawer_food to "food",
            R.id.drawer_family to "family",
        )
        private val CATEGORY_DRAWER_ITEMS = DRAWER_CATEGORY_IDS.entries.associate { (menuId, categoryId) -> categoryId to menuId }
    }
}
