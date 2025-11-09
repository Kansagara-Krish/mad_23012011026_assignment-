package com.example.mad_23012011026

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    private lateinit var signupText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge
        SystemBarsHelper.enableEdgeToEdge(this)

        setContentView(R.layout.activity_main)

        emailEditText = findViewById(R.id.emailEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        loginButton = findViewById(R.id.loginButton)
        signupText = findViewById(R.id.signupText)
        
        setupWindowInsets()
        applyTheme()

        loginButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            } else if (email == "student@2025" && password == "123") {
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }

        signupText.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun setupWindowInsets() {
        val mainLayout = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.mainLayout)
        val paddingDp = (24 * resources.displayMetrics.density).toInt()

        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())

            view.setPadding(
                systemBars.left + paddingDp,
                systemBars.top + paddingDp,
                systemBars.right + paddingDp,
                maxOf(systemBars.bottom, imeInsets.bottom) + paddingDp
            )

            insets
        }
    }

    private fun applyTheme() {
        val isDarkMode = DarkModeManager.isDarkMode(this)
        
        val backgroundColor = if (isDarkMode) 
            ContextCompat.getColor(this, R.color.darkBackgroundColor)
        else 
            ContextCompat.getColor(this, R.color.white)
        
        findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.mainLayout).setBackgroundColor(backgroundColor)
        
        val textColor = if (isDarkMode) 
            ContextCompat.getColor(this, R.color.darkEditTextTextColor)
        else 
            ContextCompat.getColor(this, R.color.editTextTextColor)
            
        val hintColor = if (isDarkMode) 
            ContextCompat.getColor(this, R.color.darkEditTextHintColor)
        else 
            ContextCompat.getColor(this, R.color.editTextHintColor)
        
        emailEditText.setTextColor(textColor)
        emailEditText.setHintTextColor(hintColor)
        passwordEditText.setTextColor(textColor)
        passwordEditText.setHintTextColor(hintColor)
        
        val editTextBackground = if (isDarkMode) 
            ContextCompat.getDrawable(this, R.drawable.edit_text_bg_dark)
        else 
            ContextCompat.getDrawable(this, R.drawable.edit_text_bg)
            
        emailEditText.background = editTextBackground
        passwordEditText.background = editTextBackground
    }
}
