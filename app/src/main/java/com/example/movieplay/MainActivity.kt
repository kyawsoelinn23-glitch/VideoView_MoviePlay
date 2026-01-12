
package com.example.movieplay

import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var videoView: VideoView
    private var lastPosition: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        videoView = findViewById(R.id.videoView)

//        val videoUri= Uri.parse("android.resource://"+packageName+"/"+R.raw.ed_sheeran_perfect)
        val videoUri = Uri.parse("android.resource://$packageName/${R.raw.ed_sheeran_perfect}")
        videoView.setVideoURI(videoUri)

        val mediaController = android.widget.MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)


        lastPosition = savedInstanceState?.getInt("lastPosition") ?: 0

        videoView.setOnPreparedListener { mp ->
            if (lastPosition > 0) {
                videoView.seekTo(lastPosition)
            }
            videoView.start()
        }

        videoView.setOnCompletionListener {
            lastPosition = 0
            videoView.start()
        }
    }

    override fun onPause() {
        super.onPause()
        lastPosition = videoView.currentPosition
        videoView.pause()
    }

    override fun onStop() {
        super.onStop()
        videoView.seekTo(lastPosition)
        videoView.pause()
    }

    override fun onResume() {
        super.onResume()
        videoView.seekTo(lastPosition)
        videoView.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        videoView.stopPlayback()
    }


}