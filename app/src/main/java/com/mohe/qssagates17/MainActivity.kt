package com.mohe.qssagates17

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    fun intqal (act:Int)  {
        when(act){
            1 -> startActivity(Intent(this,ShowActivity::class.java))
            2 ->  startActivity(Intent(this  ,WebActivity::class.java))
            3 ->  startActivity(Intent(this  ,VideoActivity::class.java))
            4 -> startActivity(Intent(this  ,AbutActivity::class.java))
            else -> {
            }
        }

    }





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Bvideo.setOnClickListener {
            intqal(3)
}
        BShow.setOnClickListener {
            intqal(1)
        }
        Bweb.setOnClickListener {
            intqal(2)
        }
        Babut.setOnClickListener {
            intqal(4)
        }

    }
}