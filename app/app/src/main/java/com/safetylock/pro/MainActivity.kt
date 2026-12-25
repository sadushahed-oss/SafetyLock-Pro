package com.safetylock.pro

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
        }

        val title = TextView(this).apply {
            text = "SafetyLock Pro"
            textSize = 28f
        }

        val subtitle = TextView(this).apply {
            text = "Your phone security starts here"
            textSize = 16f
        }

        val button = Button(this).apply {
            text = "Set Up App Lock"
            setOnClickListener {
                title.text = "SafetyLock Pro is running"
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)

        setContentView(layout)
    }
}
