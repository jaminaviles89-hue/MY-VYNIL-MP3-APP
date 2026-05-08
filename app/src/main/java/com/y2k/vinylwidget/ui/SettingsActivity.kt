package com.y2k.vinylwidget.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class SettingsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
        }

        root.addView(TextView(this).apply {
            text = "Y2K Vinyl Widget · Quick Setup"
            textSize = 20f
        })

        root.addView(Button(this).apply {
            text = "1) Habilitar acceso a notificaciones"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        })

        root.addView(TextView(this).apply {
            text = "2) Ve al launcher: mantén pulsado -> Widgets -> Y2K Vinyl Widget (4x2)."
            textSize = 15f
        })

        setContentView(root)
    }
}
