package fr.iutlan.lecteur_mp3.ui.theme.playlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import fr.iutlan.lecteur_mp3.data.local.AppDatabase
import fr.iutlan.lecteur_mp3.data.local.SongEntity

class PlaylistViewModel(application: Application) : AndroidViewModel(application) {

    private val songDao = AppDatabase.getDatabase(application).songDao()

    private val _songs = MutableLiveData<List<SongEntity>>()
    val songs: LiveData<List<SongEntity>> = _songs

    fun loadSongs() {
        if (songDao.getAllSongs().isEmpty()) {
            val demoSongs = listOf(
                SongEntity(title = "Eleau Sang Edit", artist = "Sete X Gorah", fileName = "song1"),
                SongEntity(title = "I Adore You", artist = "HUGEL x Topic x Arash feat. Daecolm", fileName = "song2"),
                SongEntity(title = "7 Seconds", artist = " Joezi · Coco · Pape Diou", fileName = "song3")
            )
            songDao.insertSongs(demoSongs)
        }

        _songs.value = songDao.getAllSongs()
    }
}
