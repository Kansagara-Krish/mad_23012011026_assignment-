package com.example.mad_23012011026

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowCompat
import com.example.mad_23012011026.DarkModeManager
import com.example.mad_23012011026.R
import java.text.SimpleDateFormat
import java.util.*

class AddReminderActivity : AppCompatActivity() {

    private lateinit var titleEditText: EditText
    private lateinit var dateEditText: EditText
    private lateinit var timeEditText: EditText
    private lateinit var categorySpinner: Spinner
    private lateinit var saveButton: Button
    private lateinit var darkModeButton: Button

    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge
        SystemBarsHelper.enableEdgeToEdge(this)

        setContentView(R.layout.activity_add_reminder)

        setupWindowInsets()

        titleEditText = findViewById(R.id.titleEditText)
        dateEditText = findViewById(R.id.dateEditText)
        timeEditText = findViewById(R.id.timeEditText)
        categorySpinner = findViewById(R.id.categorySpinner)
        saveButton = findViewById(R.id.saveButton)
        darkModeButton = findViewById(R.id.darkModeButton)

        setupCategorySpinner()
        setupDatePicker()
        setupTimePicker()
        applyTheme()

        saveButton.setOnClickListener {
            val title = titleEditText.text.toString().trim()
            val date = dateEditText.text.toString()
            val time = timeEditText.text.toString()
            val category = categorySpinner.selectedItem.toString()

            if (title.isEmpty() || date.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                val sharedPrefs = getSharedPreferences("reminders", MODE_PRIVATE)
                val reminderSet = sharedPrefs.getStringSet("reminderList", mutableSetOf())?.toMutableSet()

                val reminder = "$title\n$date at $time\nCategory: $category"
                reminderSet?.add(reminder)

                sharedPrefs.edit()
                    .putStringSet("reminderList", reminderSet)
                    .apply()

                Toast.makeText(this, "Reminder saved: $title", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        darkModeButton.setOnClickListener {
            DarkModeManager.toggleDarkMode(this)
            recreate()
        }
    }

    private fun setupWindowInsets() {
        val mainLayout = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.mainLayout)
        SystemBarsHelper.setupMainContentInsets(mainLayout, 24)
    }

    private fun setupCategorySpinner() {
        val categories = arrayOf("Assignment", "Exam", "Class", "Personal")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = adapter
    }

    private fun setupDatePicker() {
        val dateLayout = findViewById<LinearLayout>(R.id.dateLayout)
        dateLayout.setOnClickListener {
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                calendar.set(Calendar.YEAR, selectedYear)
                calendar.set(Calendar.MONTH, selectedMonth)
                calendar.set(Calendar.DAY_OF_MONTH, selectedDay)

                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                dateEditText.setText(sdf.format(calendar.time))
            }, year, month, day)

            datePickerDialog.show()
        }
    }

    private fun setupTimePicker() {
        val timeLayout = findViewById<LinearLayout>(R.id.timeLayout)
        timeLayout.setOnClickListener {
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            val timePickerDialog = TimePickerDialog(this, { _, selectedHour, selectedMinute ->
                calendar.set(Calendar.HOUR_OF_DAY, selectedHour)
                calendar.set(Calendar.MINUTE, selectedMinute)

                val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
                timeEditText.setText(sdf.format(calendar.time))
            }, hour, minute, true)

            timePickerDialog.show()
        }
    }

    private fun applyTheme() {
        val isDarkMode = DarkModeManager.isDarkMode(this)

        darkModeButton.text = if (isDarkMode) "☀️ Light Mode" else "🌙 Dark Mode"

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

        titleEditText.setTextColor(textColor)
        titleEditText.setHintTextColor(hintColor)
        dateEditText.setTextColor(textColor)
        dateEditText.setHintTextColor(hintColor)
        timeEditText.setTextColor(textColor)
        timeEditText.setHintTextColor(hintColor)

        val editTextBackground = if (isDarkMode)
            ContextCompat.getDrawable(this, R.drawable.edit_text_bg_dark)
        else
            ContextCompat.getDrawable(this, R.drawable.edit_text_bg)

        titleEditText.background = editTextBackground
        dateEditText.background = editTextBackground
        timeEditText.background = editTextBackground
    }
}
