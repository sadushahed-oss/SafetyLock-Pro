package com.safetylock.pro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(18, 24, 38)
    private val card = Color.rgb(32, 43, 64)
    private val accent = Color.rgb(0, 200, 150)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 30, 22, 20)
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val title = TextView(this).apply {
            text = "🛡 SafetyLock Pro"
            textSize = 28f
            setTextColor(white)
            setTypeface(null, Typeface.BOLD)
        }

        val subtitle = TextView(this).apply {
            text = "Your Privacy, Our Priority"
            textSize = 14f
            setTextColor(Color.LTGRAY)
        }

        content.addView(title)
        content.addView(subtitle)

        addSpace(content, 28)

        val status = TextView(this).apply {
            text = "●  PROTECTION STATUS"
            textSize = 14f
            setTextColor(accent)
        }

        content.addView(status)

        val statusCard = createCard()
        val statusText = TextView(this).apply {
            text = "Your device protection dashboard"
            textSize = 17f
            setTextColor(white)
        }

        statusCard.addView(statusText)
        content.addView(statusCard)

        addSpace(content, 20)

        addHeading(content, "Security Features")

        addFeature(content, "🔐", "PIN Protection", "Secure your private access")
        addFeature(content, "👆", "Biometric Security", "Fingerprint support (coming next)")
        addFeature(content, "📱", "App Lock", "Choose apps to protect")
        addFeature(content, "⚙️", "Admin Settings", "Manage security preferences")

        addSpace(content, 20)

        val button = Button(this).apply {
            text = "SET UP PIN"
            setTextColor(Color.BLACK)
            textSize = 16f
            setTypeface(null, Typeface.BOLD)
            setBackgroundColor(accent)

            setOnClickListener {
                startActivity(
                    android.content.Intent(
                        this@MainActivity,
                        LockActivity::class.java
                    )
                )
            }
        }

        content.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                55
            )
        )

        addSpace(content, 15)

        val footer = TextView(this).apply {
            text = "SafetyLock Pro • Version 1.0"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(Color.GRAY)
        }

        content.addView(footer)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }

    private fun createCard(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 20, 18, 20)
            setBackgroundColor(card)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.topMargin = 12
            layoutParams = params
        }
    }

    private fun addHeading(parent: LinearLayout, text: String) {
        val heading = TextView(this).apply {
            this.text = text
            textSize = 20f
            setTextColor(white)
            setTypeface(null, Typeface.BOLD)
        }
        parent.addView(heading)
    }

    private fun addFeature(
        parent: LinearLayout,
        emoji: String,
        name: String,
        description: String
    ) {
        val item = createCard()

        val nameView = TextView(this).apply {
            text = "$emoji  $name"
            textSize = 17f
            setTextColor(white)
            setTypeface(null, Typeface.BOLD)
        }

        val desc = TextView(this).apply {
            text = description
            textSize = 13f
            setTextColor(Color.LTGRAY)
        }

        item.addView(nameView)
        item.addView(desc)
        parent.addView(item)
    }

    private fun addSpace(parent: LinearLayout, height: Int) {
        val space = View(this)
        parent.addView(
            space,
            LinearLayout.LayoutParams(1, height)
        )
    }
}
