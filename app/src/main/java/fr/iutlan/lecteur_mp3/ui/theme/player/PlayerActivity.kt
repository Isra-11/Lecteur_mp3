package fr.iutlan.lecteur_mp3.ui.theme.player

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import fr.iutlan.lecteur_mp3.R
import fr.iutlan.lecteur_mp3.data.local.SongEntity
import fr.iutlan.lecteur_mp3.ui.theme.service.MusicService

class PlayerActivity : AppCompatActivity() {

    private val viewModel: PlayerViewModel by viewModels()

    private lateinit var song: SongEntity
    private var mediaPlayer: MediaPlayer? = null
    private var currentResId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player)

        val titleText = findViewById<TextView>(R.id.playerTitle)
        val artistText = findViewById<TextView>(R.id.playerArtist)
        val playButton = findViewById<ImageButton>(R.id.btnPlay)
        val pauseButton = findViewById<ImageButton>(R.id.btnPause)
        val backButton = findViewById<ImageButton>(R.id.btnBack)

        backButton.setOnClickListener { finish() }

        val songId = intent.getIntExtra("SONG_ID", -1)

        if (songId != -1) {
            song = viewModel.getSongById(songId)

            titleText.text = song.title
            artistText.text = song.artist

            currentResId = when (song.fileName) {
                "song1" -> R.raw.song1
                "song2" -> R.raw.song2
                "song3" -> R.raw.song3
                else -> 0
            }
        }

        playButton.setOnClickListener {

            val intent = Intent(this, MusicService::class.java)

            if (song.filePath.isNotEmpty()) {
                intent.putExtra("FILE_PATH", song.filePath)
            } else {
                intent.putExtra("AUDIO_RES_ID", currentResId)
            }

            startService(intent)
        }

        pauseButton.setOnClickListener {
            val intent = Intent(this, fr.iutlan.lecteur_mp3.ui.theme.service.MusicService::class.java)
            intent.action = "ACTION_PAUSE"
            startService(intent)
        }
    }

    private fun stopMusic() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    override fun onDestroy() {
        super.onDestroy()
        stopMusic()
    }
}