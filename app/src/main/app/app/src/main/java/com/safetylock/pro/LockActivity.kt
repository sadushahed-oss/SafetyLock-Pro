package com.safetylock.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class LockActivity : Activity() {

    private lateinit var pinManager: PinManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        pinManager = PinManager(this)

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
            text = if (pinManager.hasPin()) {
                "Enter your PIN"
            } else {
                "Create your new PIN"
            }
            textSize = 17f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val pin = EditText(this).apply {
            hint = "Enter 4-8 digit PIN"
            inputType = 2
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val unlock = Button(this).apply {
            text = if (pinManager.hasPin()) "UNLOCK" else "SET PIN"

            setOnClickListener {
                val enteredPin = pin.text.toString()

                if (!pinManager.hasPin()) {
                    if (pinManager.setPin(enteredPin)) {
                        Toast.makeText(
                            this@LockActivity,
                            "PIN created successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    } else {
                        pin.error = "Enter 4-8 digits"
                    }
                } else {
                    if (pinManager.verifyPin(enteredPin)) {
                        Toast.makeText(
                            this@LockActivity,
                            "Unlocked successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    } else {
                        pin.error = "Wrong PIN"
                        pin.text.clear()
                    }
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
