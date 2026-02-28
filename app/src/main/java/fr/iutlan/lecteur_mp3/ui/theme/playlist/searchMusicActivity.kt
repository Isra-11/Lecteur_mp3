package fr.iutlan.lecteur_mp3.ui.theme.playlist

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import fr.iutlan.lecteur_mp3.Api.ApiClient
import fr.iutlan.lecteur_mp3.Api.Track
import fr.iutlan.lecteur_mp3.R
import fr.iutlan.lecteur_mp3.data.local.AppDatabase
import fr.iutlan.lecteur_mp3.data.local.SongEntity
import fr.iutlan.lecteur_mp3.util.FileDownloader.downloadFile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import android.widget.EditText
import androidx.compose.material3.Button
import android.widget.Button
import fr.iutlan.lecteur_mp3.util.FileDownloader

class SearchMusicActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: SearchAdapter
    private val songs = mutableListOf<Track>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_music)

        recycler = findViewById(R.id.resultsRecycler)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = SearchAdapter(songs) { track ->
            downloadAndSave(track)
        }

        recycler.adapter = adapter

        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val btnDone = findViewById<Button>(R.id.btnDone)
        val input = findViewById<EditText>(R.id.searchInput)

        btnSearch.setOnClickListener {
            searchMusic(input.text.toString())
        }

        // bouton terminé
        btnDone.setOnClickListener {
            finish()
        }
    }

    private fun searchMusic(query: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val response = ApiClient.api.searchTracks(
                clientId = "d953e946",
                query = query
            )

            withContext(Dispatchers.Main) {
                songs.clear()
                songs.addAll(response.results)
                adapter.notifyDataSetChanged()
            }
        }
    }

    private fun downloadAndSave(track: Track) {
        CoroutineScope(Dispatchers.IO).launch {

            val path = FileDownloader.downloadFile(
                this@SearchMusicActivity,
                track.audio,
                track.name
            )

            val db = AppDatabase.getDatabase(this@SearchMusicActivity)

            db.songDao().insertSongs(
                listOf(
                    SongEntity(
                        title = track.name,
                        artist = track.artist_name,
                        fileName = "",
                        filePath = path
                    )
                )
            )
        }
    }
}