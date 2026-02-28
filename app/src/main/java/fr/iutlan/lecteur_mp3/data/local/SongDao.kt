package fr.iutlan.lecteur_mp3.data.local


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SongDao {

    @Query("SELECT * FROM songs")
    fun getAllSongs(): List<SongEntity>

    @Query("SELECT * FROM songs WHERE id = :songId")
    fun getSongById(songId: Int): SongEntity

    @Insert
    fun insertSongs(songs: List<SongEntity>)
}
