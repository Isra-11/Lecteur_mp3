package fr.iutlan.lecteur_mp3.ui.theme.player


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import fr.iutlan.lecteur_mp3.data.local.AppDatabase
import fr.iutlan.lecteur_mp3.data.local.SongEntity


class PlayerViewModel(application: Application) : AndroidViewModel(application) {

    private val songDao = AppDatabase.getDatabase(application).songDao()

    fun getSongById(songId: Int): SongEntity {
        return songDao.getSongById(songId)
    }
}
