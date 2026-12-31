package com.gomz.carlauncher

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.wifi.WifiManager
import android.os.Bundle
import android.text.format.Formatter
import android.view.Gravity
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import java.net.NetworkInterface
import java.util.Collections

class MainActivity : ComponentActivity() {
    private lateinit var status: TextView
    private lateinit var address: TextView

    private val projectionLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            val service = Intent(this, ProjectionService::class.java)
                .putExtra(ProjectionService.EXTRA_RESULT, result.resultCode)
                .putExtra(ProjectionService.EXTRA_DATA, result.data)
            ContextCompat.startForegroundService(this, service)
            status.text = "Projection dimulai. Buka alamat di browser head unit."
        } else status.text = "Izin screen capture dibatalkan."
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
            setPadding(28, 40, 28, 32); setBackgroundColor(0xff071827.toInt())
        }
        fun label(text: String, size: Float, color: Int) = TextView(this).apply {
            this.text = text; textSize = size; setTextColor(color); gravity = Gravity.CENTER
        }
        root.addView(label("GOMZ CAR LAUNCHER", 25f, 0xff20c7c7.toInt()))
        root.addView(label("SCREEN PROJECTION", 14f, 0xffffffff.toInt()))
        status = label("Siap memulai proyeksi layar.", 15f, 0xffd8e5ee.toInt())
        root.addView(status)
        address = label("Alamat lokal: ${localIp()}:8080", 16f, 0xffffffff.toInt())
        root.addView(address)
        val start = Button(this).apply { text = "MULAI PROJECTION"; setOnClickListener {
            val manager = getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            projectionLauncher.launch(manager.createScreenCaptureIntent())
        } }
        root.addView(start)
        val stop = Button(this).apply { text = "STOP PROJECTION"; setOnClickListener {
            startService(Intent(this@MainActivity, ProjectionService::class.java).setAction(ProjectionService.ACTION_STOP))
            status.text = "Projection dihentikan."
        } }
        root.addView(stop)
        val copy = Button(this).apply { text = "SALIN ALAMAT"; setOnClickListener {
            val url = "http://${localIp()}:8080"
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("Gomz URL", url))
            Toast.makeText(this@MainActivity, "Alamat disalin: $url", Toast.LENGTH_LONG).show()
        } }
        root.addView(copy)
        root.addView(label("Hubungkan ponsel dan head unit ke Wi-Fi/jaringan lokal yang sama. Buka alamat di browser head unit. Gunakan hanya saat kendaraan parkir.", 13f, 0xff9fb3c2.toInt()))
        setContentView(root)
    }

    private fun localIp(): String {
        return try {
            val interfaces = Collections.list(NetworkInterface.getNetworkInterfaces())
            for (intf in interfaces) for (addr in Collections.list(intf.inetAddresses)) {
                if (!addr.isLoopbackAddress && addr is java.net.Inet4Address) return addr.hostAddress ?: "IP tidak ditemukan"
            }
            "IP tidak ditemukan"
        } catch (_: Exception) { "IP tidak ditemukan" }
    }
}
