package com.system.locker

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val reqOverlay = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }

        val title = TextView(this).apply {
            text = "System Locker"
            textSize = 22f
        }

        val status = TextView(this).apply {
            text = "Дай разрешение и жми кнопку"
            textSize = 14f
            setPadding(0, 24, 0, 24)
        }

        val overlayBtn = Button(this).apply {
            text = "1. Разрешение поверх окон"
            setOnClickListener {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivityForResult(intent, reqOverlay)
                }
            }
        }

        val lockBtn = Button(this).apply {
            text = "2. ЗАБЛОКИРОВАТЬ ЭКРАН"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(this@MainActivity, LockService::class.java)
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        startForegroundService(intent)
                    } else {
                        startService(intent)
                    }
                } else {
                    status.text = "Нет разрешения!"
                }
            }
        }

        root.addView(title)
        root.addView(status)
        root.addView(overlayBtn)
        root.addView(lockBtn)
        setContentView(root)
    }
}
