package com.example.mad_23012011026

import android.content.Context
import android.content.SharedPreferences

object DarkModeManager {
    private const val PREF_NAME = "dark_mode_prefs"
    private const val KEY_IS_DARK_MODE = "is_dark_mode"
    
    fun isDarkMode(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_IS_DARK_MODE, false)
    }
    
    fun setDarkMode(context: Context, isDarkMode: Boolean) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_IS_DARK_MODE, isDarkMode).apply()
    }
    
    fun toggleDarkMode(context: Context) {
        val currentMode = isDarkMode(context)
        setDarkMode(context, !currentMode)
    }
}
