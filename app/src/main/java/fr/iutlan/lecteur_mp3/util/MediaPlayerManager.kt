import android.content.Context
import android.media.MediaPlayer

object MediaPlayerManager {

    private var mediaPlayer: MediaPlayer? = null

    fun play(context: Context, audioResId: Int) {
        stop()

        mediaPlayer = MediaPlayer.create(context.applicationContext, audioResId)
        mediaPlayer?.start()
    }

    fun pause() {
        mediaPlayer?.pause()
    }

    fun stop() {
        mediaPlayer?.release()
        mediaPlayer = null
    }

    fun isPlaying(): Boolean {
        return mediaPlayer?.isPlaying ?: false
    }
}