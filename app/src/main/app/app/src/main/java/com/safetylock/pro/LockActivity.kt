package com.safetylock.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.text.InputType
import android.widget.*

class LockActivity : Activity() {

    private lateinit var pinManager: PinManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        pinManager = PinManager(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(18, 24, 38))
        }

        val title = TextView(this).apply {
            text = "🔐 SafetyLock Pro"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = if (pinManager.hasPin())
                "Enter your security PIN"
            else
                "Create your security PIN"

            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val pinInput = EditText(this).apply {
            hint = "Enter 4-8 digit PIN"
            inputType = InputType.TYPE_CLASS_NUMBER or
                InputType.TYPE_NUMBER_VARIATION_PASSWORD
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = if (pinManager.hasPin()) "UNLOCK" else "CREATE PIN"

            setOnClickListener {
                val pin = pinInput.text.toString()

                if (pin.length !in 4..8 || !pin.all { it.isDigit() }) {
                    Toast.makeText(
                        this@LockActivity,
                        "Enter a valid 4-8 digit PIN",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                if (!pinManager.hasPin()) {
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
                        "Unlocked successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()

                } else {
                    pinInput.text.clear()

                    Toast.makeText(
                        this@LockActivity,
                        "Incorrect PIN",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)

        val space = android.view.View(this)
        layout.addView(space, LinearLayout.LayoutParams(1, 25))

        layout.addView(pinInput)

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                55
            )
        )

        setContentView(layout)
    }
}
