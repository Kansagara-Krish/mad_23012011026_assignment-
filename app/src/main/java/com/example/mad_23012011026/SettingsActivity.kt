package com.example.mad_23012011026

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.materialswitch.MaterialSwitch

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge
        SystemBarsHelper.enableEdgeToEdge(this)

        setContentView(R.layout.activity_settings)

        setupWindowInsets()

        val toolbar = findViewById<MaterialToolbar>(R.id.settingsToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val darkModeSwitch = findViewById<MaterialSwitch>(R.id.darkModeSwitch)
        darkModeSwitch.isChecked = DarkModeManager.isDarkMode(this)
        darkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            DarkModeManager.setDarkMode(this, isChecked)
            recreate()
        }
    }

    private fun setupWindowInsets() {
        val toolbar = findViewById<MaterialToolbar>(R.id.settingsToolbar)
        val rootView = findViewById<android.view.ViewGroup>(R.id.settingsMainLayout)

        SystemBarsHelper.setupSimpleActivityInsets(rootView, toolbar)
    }
}
