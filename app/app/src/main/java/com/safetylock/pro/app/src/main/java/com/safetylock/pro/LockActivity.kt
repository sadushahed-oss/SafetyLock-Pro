package com.safetylock.pro

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class LockActivity : Activity() {

    private lateinit var pinManager: PinManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        pinManager = PinManager(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "SafetyLock Pro"
            textSize = 26f
        }

        val pinInput = EditText(this).apply {
            hint = "Enter 4-8 digit PIN"
            inputType = InputType.TYPE_CLASS_NUMBER or
                InputType.TYPE_NUMBER_VARIATION_PASSWORD
        }

        val button = Button(this).apply {
            text = "Continue"
            setOnClickListener {
                val pin = pinInput.text.toString()

                if (pin.length !in 4..8 || !pin.all { it.isDigit() }) {
                    Toast.makeText(
                        this@LockActivity,
                        "Enter a 4-8 digit PIN",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (!pinManager.hasPin()) {
                    pinManager.savePin(pin)
                    Toast.makeText(
                        this@LockActivity,
                        "PIN created successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else if (pinManager.verifyPin(pin)) {
                    Toast.makeText(
                        this@LockActivity,
                        "Unlocked",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    pinInput.text.clear()
                    Toast.makeText(
                        this@LockActivity,
                        "Wrong PIN",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(pinInput)
        layout.addView(button)

        setContentView(layout)
    }
}
