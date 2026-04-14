package com.example.conquistadoresaplicacion

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.MediaController
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class VideosAlivioambre : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_videos_alivioambre)

        val videoView = findViewById<VideoView>(R.id.videoView)
        val playButton = findViewById<Button>(R.id.Videoplay)


        playButton.setOnClickListener {
            val video = findViewById<VideoView>(R.id.videoView)

            val uri = Uri.parse("android.resource://" + packageName + "/raw/alivio")

            video.setVideoURI(uri)
            video.requestFocus()
            video.resume()
            video.start()
        }
    }
}
