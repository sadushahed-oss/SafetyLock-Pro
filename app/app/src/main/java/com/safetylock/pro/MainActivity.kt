package com.safetylock.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(18, 24, 38))
        }

        val title = TextView(this).apply {
            text = "🛡 SafetyLock Pro"
            textSize = 28f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setTypeface(null, Typeface.BOLD)
        }

        val subtitle = TextView(this).apply {
            text = "Your Privacy, Our Priority"
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
        }

        val button = Button(this).apply {
            text = "SET UP PIN"
            textSize = 17f

            setOnClickListener {
                val intent = android.content.Intent(
                    this@MainActivity,
                    LockActivity::class.java
                )
                startActivity(intent)
            }
        }

        root.addView(title)
        root.addView(subtitle)

        val space = android.view.View(this)
        root.addView(space, LinearLayout.LayoutParams(1, 35))

        root.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                60
            )
        )

        setContentView(root)
    }
}
