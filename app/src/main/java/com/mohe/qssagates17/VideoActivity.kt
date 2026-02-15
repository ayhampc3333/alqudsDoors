package com.mohe.qssagates17

import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.MediaController
import kotlinx.android.synthetic.main.activity_video.*

class VideoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video)
        videoView.setVideoURI(Uri.parse("android.resource://" + packageName + "/"+R.raw.videoqds))
        val media =MediaController(this)
        videoView.setMediaController(media)
        videoView.start()
    }
}