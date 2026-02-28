package fr.iutlan.lecteur_mp3.util

import android.content.Context
import java.io.File
import java.io.FileOutputStream
import okhttp3.OkHttpClient
import okhttp3.Request
import okio.buffer
import okio.sink

object FileDownloader {

    fun downloadFile(context: Context, url: String, fileName: String): String {

        val file = File(context.filesDir, "$fileName.mp3")

        val request = Request.Builder().url(url).build()
        val client = OkHttpClient()

        val response = client.newCall(request).execute()
        val sink = file.sink().buffer()
        sink.writeAll(response.body!!.source())
        sink.close()

        return file.absolutePath
    }
}