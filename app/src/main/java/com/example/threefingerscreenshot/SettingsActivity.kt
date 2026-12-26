package com.example.threefingerscreenshot

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Switch

class SettingsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("prefs", Context.MODE_PRIVATE)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(64, 96, 64, 64)
        }

        val lockScreenSwitch = Switch(this).apply {
            text = "Allow screenshot on lock screen"
            textSize = 18f
            isChecked = prefs.getBoolean("allow_on_lock_screen", false)
            setOnCheckedChangeListener { _, isChecked ->
                prefs.edit().putBoolean("allow_on_lock_screen", isChecked).apply()
            }
        }

        layout.addView(lockScreenSwitch)
        setContentView(layout)
    }
}