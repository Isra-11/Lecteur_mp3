package fr.iutlan.lecteur_mp3.ui.theme.playlist

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import fr.iutlan.lecteur_mp3.R
import fr.iutlan.lecteur_mp3.data.local.SongEntity
import fr.iutlan.lecteur_mp3.ui.theme.service.MusicService

class SongAdapter(
    private val songs: List<SongEntity>,
    private val context: Context,
    private val onClick: (SongEntity) -> Unit
) : RecyclerView.Adapter<SongAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title = view.findViewById<TextView>(R.id.songTitle)
        val artist = view.findViewById<TextView>(R.id.songArtist)
        val playBtn = view.findViewById<ImageButton>(R.id.btnItemPlay)
        val stopBtn = view.findViewById<ImageButton>(R.id.btnItemStop)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_song, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = songs.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val song = songs[position]

        holder.title.text = song.title
        holder.artist.text = song.artist

        // 👉 ouvrir PlayerActivity si click sur item
        holder.itemView.setOnClickListener {
            onClick(song)
        }

        // 🎧 PLAY
        holder.playBtn.setOnClickListener {

            val intent = Intent(context, MusicService::class.java)

            if (song.filePath.isNotEmpty()) {
                intent.putExtra("FILE_PATH", song.filePath)
            } else {

                val resId = when (song.fileName) {
                    "song1" -> R.raw.song1
                    "song2" -> R.raw.song2
                    "song3" -> R.raw.song3
                    else -> 0
                }

                intent.putExtra("AUDIO_RES_ID", resId)
            }

            context.startService(intent)
        }

        // ⏸️ PAUSE / STOP
        holder.stopBtn.setOnClickListener {

            val intent = Intent(context, MusicService::class.java)
            intent.action = "ACTION_PAUSE"
            context.startService(intent)
        }
    }
}