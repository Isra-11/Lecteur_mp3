package fr.iutlan.lecteur_mp3.ui.theme.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat.getSystemService
import fr.iutlan.lecteur_mp3.R
import fr.iutlan.lecteur_mp3.ui.theme.playlist.PlaylistActivity

class MusicService : Service() {
    private var mediaPlayer: MediaPlayer? = null
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }


    private var currentResId: Int = 0
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        when (intent?.action) {

            "ACTION_PLAY" -> {
                if (currentResId != 0 && mediaPlayer == null) {
                    playMusic(currentResId)
                }
            }

            "ACTION_PAUSE" -> {
                stopMusic()
            }

            else -> {

                val filePath = intent?.getStringExtra("FILE_PATH")

                if (filePath != null) {
                    playMusic(filePath = filePath)
                } else {

                    val musicResId = intent?.getIntExtra("AUDIO_RES_ID", 0) ?: 0

                    if (musicResId != 0) {
                        currentResId = musicResId
                        playMusic(resId = musicResId)
                    }
                }
            }
        }

        startForeground(1, buildNotification("Lecture en cours"))

        return START_STICKY
    }

    private fun playMusic(resId: Int = 0, filePath: String? = null) {

        stopMusic()

        mediaPlayer = MediaPlayer()

        if (filePath != null) {
            mediaPlayer?.setDataSource(filePath)
            mediaPlayer?.prepare()
        } else {
            mediaPlayer = MediaPlayer.create(applicationContext, resId)
        }

        mediaPlayer?.start()

        startForeground(1, buildNotification("Lecture en cours"))
    }

    private fun stopMusic() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        stopForeground(true)
    }

    private fun createNotification(message: String): Notification {
        val channelId = "music_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Music Player",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
        return NotificationCompat.Builder(this, channelId)
            .setContentTitle("Lecteur MP3")
            .setContentText(message)
            .setSmallIcon(R.drawable.baseline_play_arrow_24)
            .setOngoing(true)
            .build()
    }
    override fun onDestroy() {
        super.onDestroy()
        stopMusic()
    }
    private fun buildNotification(title: String): Notification {

        val channelId = "music_channel"

        // Intent pour ouvrir l'app
        val openAppIntent = Intent(this, PlaylistActivity::class.java)

        val openAppPendingIntent = PendingIntent.getActivity(
            this,
            0,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val playIntent = Intent(this, MusicService::class.java).apply {
            action = "ACTION_PLAY"
        }

        val pauseIntent = Intent(this, MusicService::class.java).apply {
            action = "ACTION_PAUSE"
        }

        val playPendingIntent = PendingIntent.getService(
            this, 1, playIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val pausePendingIntent = PendingIntent.getService(
            this, 2, pauseIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, channelId)
            .setContentTitle(title)
            .setContentText("Lecture en cours")
            .setSmallIcon(R.drawable.ic_music)
            .setContentIntent(openAppPendingIntent) // ⭐ OUVRIR APP
            .addAction(R.drawable.baseline_play_arrow_24, "Play", playPendingIntent)
            .addAction(R.drawable.outline_align_justify_space_even_24, "Pause", pausePendingIntent)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }
    private fun createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                "music_channel",
                "Music Player",
                NotificationManager.IMPORTANCE_LOW
            )

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }



}