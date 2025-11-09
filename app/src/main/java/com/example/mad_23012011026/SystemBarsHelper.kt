package com.example.mad_23012011026

import android.app.Activity
import android.os.Build
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

object SystemBarsHelper {

    /**
     * Enables edge-to-edge experience and sets up proper system bars handling
     */
    fun enableEdgeToEdge(activity: Activity) {
        WindowCompat.setDecorFitsSystemWindows(activity.window, false)
    }

    /**
     * Sets up window insets for a simple activity with toolbar
     */
    fun setupSimpleActivityInsets(rootView: View, toolbar: View?) {
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // Apply top inset to toolbar if present
            toolbar?.setPadding(
                toolbar.paddingLeft,
                systemBars.top,
                toolbar.paddingRight,
                toolbar.paddingBottom
            )

            // Apply side and bottom insets to main content
            view.setPadding(
                systemBars.left,
                if (toolbar != null) 0 else systemBars.top, // Don't add top if toolbar handles it
                systemBars.right,
                systemBars.bottom
            )

            insets
        }
    }

    /**
     * Sets up window insets for main content with padding
     */
    fun setupMainContentInsets(view: View, originalPadding: Int = 24) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // Apply system bar insets as padding while preserving original padding
            v.setPadding(
                systemBars.left + originalPadding,
                systemBars.top + originalPadding,
                systemBars.right + originalPadding,
                systemBars.bottom + originalPadding
            )

            insets
        }
    }

    /**
     * Sets up window insets for home activity with AppBar and BottomNavigation
     */
    fun setupHomeActivityInsets(drawerLayout: View, toolbar: View, bottomNav: View) {
        ViewCompat.setOnApplyWindowInsetsListener(drawerLayout) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // Apply top inset to toolbar
            toolbar.setPadding(
                toolbar.paddingLeft,
                systemBars.top,
                toolbar.paddingRight,
                toolbar.paddingBottom
            )

            // Apply bottom inset to bottom navigation
            bottomNav.setPadding(
                bottomNav.paddingLeft,
                bottomNav.paddingTop,
                bottomNav.paddingRight,
                systemBars.bottom
            )

            insets
        }
    }

    /**
     * Handles keyboard insets for better IME behavior
     */
    fun setupKeyboardInsets(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())
            val systemBarsInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBarsInsets.left,
                systemBarsInsets.top,
                systemBarsInsets.right,
                maxOf(systemBarsInsets.bottom, imeInsets.bottom)
            )

            insets
        }
    }

    /**
     * Updates system bar colors based on theme
     */
    fun updateSystemBarColors(activity: Activity, isDarkMode: Boolean) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val window = activity.window
            val decorView = window.decorView

            if (isDarkMode) {
                decorView.systemUiVisibility = decorView.systemUiVisibility and
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()
            } else {
                decorView.systemUiVisibility = decorView.systemUiVisibility or
                    View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                if (isDarkMode) {
                    decorView.systemUiVisibility = decorView.systemUiVisibility and
                        View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR.inv()
                } else {
                    decorView.systemUiVisibility = decorView.systemUiVisibility or
                        View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
                }
            }
        }
    }
}
