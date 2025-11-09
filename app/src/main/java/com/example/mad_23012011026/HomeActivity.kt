package com.example.mad_23012011026

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class HomeActivity : AppCompatActivity() {

    private lateinit var greetingText: TextView
    private lateinit var addReminderButton: Button
    private lateinit var stopNotificationButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge
        SystemBarsHelper.enableEdgeToEdge(this)

        setContentView(R.layout.activity_home)

        setupWindowInsets()

        greetingText = findViewById(R.id.greetingText)
        addReminderButton = findViewById(R.id.addReminderButton)
        stopNotificationButton = findViewById(R.id.stopNotificationButton)

        // Top App Bar
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        setSupportActionBar(toolbar)

        val drawerLayout = findViewById<DrawerLayout>(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)

        toolbar.setNavigationOnClickListener {
            if (drawerLayout.isDrawerOpen(androidx.core.view.GravityCompat.START)) {
                drawerLayout.closeDrawer(androidx.core.view.GravityCompat.START)
            } else {
                drawerLayout.openDrawer(androidx.core.view.GravityCompat.START)
            }
        }

        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Stay on home
                    drawerLayout.closeDrawer(androidx.core.view.GravityCompat.START)
                    true
                }
                R.id.nav_add -> {
                    startActivity(Intent(this, AddReminderActivity::class.java))
                    drawerLayout.closeDrawer(androidx.core.view.GravityCompat.START)
                    true
                }
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    drawerLayout.closeDrawer(androidx.core.view.GravityCompat.START)
                    true
                }
                R.id.nav_about -> {
                    startActivity(Intent(this, AboutActivity::class.java))
                    drawerLayout.closeDrawer(androidx.core.view.GravityCompat.START)
                    true
                }
                else -> false
            }
        }

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    true
                }
                R.id.nav_add -> {
                    startActivity(Intent(this, AddReminderActivity::class.java))
                    true
                }
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }
        bottomNav.selectedItemId = R.id.nav_home

        greetingText.text = "Hello, Student 👋"
        
        applyTheme()
        loadReminders()

        addReminderButton.setOnClickListener {
            val intent = Intent(this, AddReminderActivity::class.java)
            startActivity(intent)
        }
        
        // Dark mode is toggled via app bar action or Settings
        
        stopNotificationButton.setOnClickListener {
            NotificationManager.stopNotification(this)
            stopNotificationButton.visibility = android.view.View.GONE
        }
    }

    private fun setupWindowInsets() {
        val drawerLayout = findViewById<DrawerLayout>(R.id.drawerLayout)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)

        SystemBarsHelper.setupHomeActivityInsets(drawerLayout, toolbar, bottomNav)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.top_app_bar_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_search -> {
                android.widget.Toast.makeText(this, "Search coming soon", android.widget.Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_dark_mode -> {
                DarkModeManager.toggleDarkMode(this)
                recreate()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onResume() {
        super.onResume()
        loadReminders()
        checkForNotifications()
    }

    private fun loadReminders() {
        val reminderContainer = findViewById<LinearLayout>(R.id.reminderContainer)
        reminderContainer.removeAllViews()

        val sharedPrefs = getSharedPreferences("reminders", MODE_PRIVATE)
        val reminders = sharedPrefs.getStringSet("reminderList", null)

        if (reminders.isNullOrEmpty()) {
            val noReminderText = TextView(this).apply {
                text = "You have no reminders today."
                setTextColor(if (DarkModeManager.isDarkMode(this@HomeActivity)) 
                    ContextCompat.getColor(this@HomeActivity, R.color.darkSecondaryTextColor)
                else 
                    ContextCompat.getColor(this@HomeActivity, android.R.color.darker_gray))
                textSize = 16f
                textAlignment = TextView.TEXT_ALIGNMENT_CENTER
            }
            reminderContainer.addView(noReminderText)
        } else {
            for (reminder in reminders) {
                val parts = reminder.split("\n")
                val title = parts.getOrNull(0) ?: "Title"
                val dateTime = parts.getOrNull(1) ?: "Date/Time"
                val category = parts.getOrNull(2) ?: "Category"

                val rowLayout = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    setPadding(8, 8, 8, 8)
                }

                val rowText = TextView(this).apply {
                    text = "$title  |  $dateTime  |  $category"
                    textSize = 14f
                    setTextColor(if (DarkModeManager.isDarkMode(this@HomeActivity)) 
                        ContextCompat.getColor(this@HomeActivity, R.color.darkPrimaryTextColor)
                    else 
                        ContextCompat.getColor(this@HomeActivity, android.R.color.black))
                }

                rowLayout.addView(rowText)
                reminderContainer.addView(rowLayout)
            }
        }
    }
    
    private fun applyTheme() {
        val isDarkMode = DarkModeManager.isDarkMode(this)
        
    // App bar reflects theme; no per-button label needed
        
        val backgroundColor = if (isDarkMode) 
            ContextCompat.getColor(this, R.color.darkBackgroundColor)
        else 
            ContextCompat.getColor(this, R.color.white)
        
        findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.mainLayout).setBackgroundColor(backgroundColor)
        
        greetingText.setTextColor(if (isDarkMode) 
            ContextCompat.getColor(this, R.color.darkPrimaryTextColor)
        else 
            ContextCompat.getColor(this, R.color.primaryTextColor))
    }
    
    private fun checkForNotifications() {
        val sharedPrefs = getSharedPreferences("notification_status", MODE_PRIVATE)
        val isNotificationPlaying = sharedPrefs.getBoolean("is_playing", false)
        
        if (!isNotificationPlaying) {
            NotificationManager.checkReminders(this)
        }
        
        if (isNotificationPlaying) {
            stopNotificationButton.visibility = android.view.View.VISIBLE
        } else {
            stopNotificationButton.visibility = android.view.View.GONE
        }
    }
}
