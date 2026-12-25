package com.safetylock.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class LockActivity : Activity() {

    private val correctPin = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(18, 24, 38))
        }

        val title = TextView(this).apply {
            text = "SafetyLock Pro"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val message = TextView(this).apply {
            text = "Enter your PIN to unlock"
            textSize = 17f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val pin = EditText(this).apply {
            hint = "Enter 4 digit PIN"
            inputType = 2
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val unlock = Button(this).apply {
            text = "UNLOCK"
            setOnClickListener {
                if (pin.text.toString() == correctPin) {
                    Toast.makeText(
                        this@LockActivity,
                        "Unlocked successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    Toast.makeText(
                        this@LockActivity,
                        "Wrong PIN!",
                        Toast.LENGTH_SHORT
                    ).show()
                    pin.text.clear()
                }
            }
        }

        layout.addView(title)
        layout.addView(message)
        layout.addView(pin)
        layout.addView(unlock)

        setContentView(layout)
    }
}
