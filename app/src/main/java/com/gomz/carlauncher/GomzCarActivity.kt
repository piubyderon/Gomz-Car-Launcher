package com.gomz.carlauncher

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.TextView
import com.google.android.apps.auto.sdk.CarActivity

class GomzCarActivity : CarActivity() {
    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 20, 28, 20)
            setBackgroundColor(0xFF101820.toInt())
        }
        val title = TextView(this).apply {
            text = "GOMZ  •  VIDEO"
            textSize = 22f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(0, 0, 0, 16)
        }
        val web = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = true
            webChromeClient = WebChromeClient()
            webViewClient = WebViewClient()
            loadData("""
                <html><meta name="viewport" content="width=device-width, initial-scale=1">
                <body style="margin:0;background:#101820;color:white;font-family:sans-serif">
                <h2>Gomz Car Launcher</h2><p>Antarmuka video internal Gomz.</p>
                <p>Masukkan tautan video saat kendaraan parkir.</p>
                <form onsubmit="event.preventDefault();document.getElementById('v').src=document.getElementById('u').value">
                <input id="u" type="url" placeholder="https://..." style="width:75%;padding:12px">
                <button style="padding:12px">BUKA</button></form>
                <video id="v" controls playsinline style="width:100%;margin-top:16px"></video>
                </body></html>
            """.trimIndent(), "text/html", "UTF-8")
        }
        root.addView(title)
        root.addView(web, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        setContentView(root)
    }

    override fun onBackPressed() { finish() }
}
