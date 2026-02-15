package com.mohe.qssagates17

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_details.*

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)
        var m =intent.extras
        var Mname=m!!["namedoor"]
        var Malhala=m!!["alhaladoor"]
        var Mmoqa=m!!["moqadoor"]
        var Mtfasel=m!!["tfaseldoor"]
        var Mimg=m!!["imgdoor"].toString().toInt()

        texttitelDetails.text=Mname.toString()
        imageViewDetalis.setImageResource(Mimg)
        textViewhala.text= "الحالة : $Malhala"
        textViewmoqa.text="الموقع : $Mmoqa"
        textViewtfasel.text="تفاصيل : $Mtfasel"



    }
}