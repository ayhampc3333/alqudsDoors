package com.mohe.qssagates17

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.KeyEvent
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import kotlinx.android.synthetic.main.activity_web.*

class WebActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_web)
        web.settings.javaScriptEnabled
        var url=""
        web.webViewClient = object :WebViewClient(){
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?, ): Boolean {
                url=request.toString()
                return false
            }
        }
web.loadUrl("https://arabicpost.net/")



    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {

        return if (keyCode==KeyEvent.KEYCODE_BACK && web.canGoBack()){
            web.goBack()
            true
        }else super.onKeyDown(keyCode, event)

    }
}