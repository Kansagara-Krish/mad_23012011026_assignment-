package com.example.mad_23012011026

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val passwordEditText = findViewById<EditText>(R.id.registerPasswordEditText)
        val confirmPasswordEditText = findViewById<EditText>(R.id.confirmPasswordEditText)
        val registerButton = findViewById<Button>(R.id.registerButton)
        val loginRedirectText = findViewById<TextView>(R.id.loginRedirectText)
        
        applyTheme()

        registerButton.setOnClickListener {
            val password = passwordEditText.text.toString()
            val confirmPassword = confirmPasswordEditText.text.toString()

            if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Thank you for registration", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

        loginRedirectText.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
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
        
        val passwordEditText = findViewById<EditText>(R.id.registerPasswordEditText)
        val confirmPasswordEditText = findViewById<EditText>(R.id.confirmPasswordEditText)
        
        passwordEditText.setTextColor(textColor)
        passwordEditText.setHintTextColor(hintColor)
        confirmPasswordEditText.setTextColor(textColor)
        confirmPasswordEditText.setHintTextColor(hintColor)
        
        val editTextBackground = if (isDarkMode) 
            ContextCompat.getDrawable(this, R.drawable.edit_text_bg_dark)
        else 
            ContextCompat.getDrawable(this, R.drawable.edit_text_bg)
            
        passwordEditText.background = editTextBackground
        confirmPasswordEditText.background = editTextBackground
    }
}
