package com.example.mad_23012011026

import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.media.RingtoneManager
import android.net.Uri
import android.os.IBinder
import android.widget.Toast

class ReminderNotificationService : Service() {
    
    private var mediaPlayer: MediaPlayer? = null
    private var isPlaying = false
    
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
    
    override fun onCreate() {
        super.onCreate()
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.getStringExtra("action")) {
            "play" -> playNotification()
            "stop" -> stopNotification()
        }
        return START_STICKY
    }
    
    private fun playNotification() {
        if (!isPlaying) {
            try {
                val notificationUri: Uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                mediaPlayer = MediaPlayer.create(this, notificationUri)
                mediaPlayer?.isLooping = true
                mediaPlayer?.start()
                isPlaying = true
                
                val sharedPrefs = getSharedPreferences("notification_status", MODE_PRIVATE)
                sharedPrefs.edit().putBoolean("is_playing", true).apply()
                
                Toast.makeText(this, "Reminder Alert!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this, "Notification sound not available", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun stopNotification() {
        if (isPlaying && mediaPlayer != null) {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
            isPlaying = false
            
            val sharedPrefs = getSharedPreferences("notification_status", MODE_PRIVATE)
            sharedPrefs.edit().putBoolean("is_playing", false).apply()
            
            Toast.makeText(this, "Notification stopped", Toast.LENGTH_SHORT).show()
            stopSelf()
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        if (mediaPlayer != null) {
            mediaPlayer?.release()
            mediaPlayer = null
        }
    }
}
