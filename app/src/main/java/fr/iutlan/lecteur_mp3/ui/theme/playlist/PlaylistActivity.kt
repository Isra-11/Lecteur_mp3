package fr.iutlan.lecteur_mp3.ui.theme.playlist

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import fr.iutlan.lecteur_mp3.R
import fr.iutlan.lecteur_mp3.ui.theme.player.PlayerActivity

class PlaylistActivity : AppCompatActivity() {

    private val viewModel: PlaylistViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playlist)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val fab = findViewById<FloatingActionButton>(R.id.fabAdd)

        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.loadSongs()

        viewModel.songs.observe(this) { songs ->
            recyclerView.adapter = SongAdapter(songs, this) { song ->
                val intent = Intent(this, PlayerActivity::class.java)
                intent.putExtra("SONG_ID", song.id)
                startActivity(intent)
            }
        }

        fab.setOnClickListener {
            startActivity(Intent(this, SearchMusicActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadSongs() // ⭐ refresh playlist après retour
    }
}