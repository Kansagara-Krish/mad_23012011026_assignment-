package com.example.mad_23012011026

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.*

object NotificationManager {
    
    private var lastCheckedDate = ""
    
    fun startNotification(context: Context) {
        val intent = Intent(context, ReminderNotificationService::class.java)
        intent.putExtra("action", "play")
        context.startService(intent)
    }
    
    fun stopNotification(context: Context) {
        val intent = Intent(context, ReminderNotificationService::class.java)
        intent.putExtra("action", "stop")
        context.startService(intent)
    }
    
    fun checkReminders(context: Context) {
        val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        
        if (lastCheckedDate != currentDate) {
            resetTriggeredReminders(context)
            lastCheckedDate = currentDate
        }
        
        val sharedPrefs = context.getSharedPreferences("reminders", Context.MODE_PRIVATE)
        val reminders = sharedPrefs.getStringSet("reminderList", null)
        
        if (!reminders.isNullOrEmpty()) {
            val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            
            val notificationPrefs = context.getSharedPreferences("notification_status", Context.MODE_PRIVATE)
            val triggeredReminders = notificationPrefs.getStringSet("triggered_reminders", mutableSetOf())?.toMutableSet() ?: mutableSetOf()
            
            for (reminder in reminders) {
                val parts = reminder.split("\n")
                if (parts.size >= 2) {
                    val dateTime = parts[1]
                    val reminderKey = "$currentDate-$currentTime"
                    
                    if (dateTime.contains(currentDate) && dateTime.contains(currentTime) && !triggeredReminders.contains(reminderKey)) {
                        triggeredReminders.add(reminderKey)
                        notificationPrefs.edit().putStringSet("triggered_reminders", triggeredReminders).apply()
                        startNotification(context)
                        break
                    }
                }
            }
        }
    }
    
    private fun resetTriggeredReminders(context: Context) {
        val notificationPrefs = context.getSharedPreferences("notification_status", Context.MODE_PRIVATE)
        notificationPrefs.edit().putStringSet("triggered_reminders", mutableSetOf()).apply()
    }
}
