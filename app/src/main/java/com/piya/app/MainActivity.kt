
package com.piya.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val blue = Color.rgb(65, 95, 220)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(25, 30, 25, 30)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "PIYA ❤️"
        title.textSize = 38f
        title.setTextColor(blue)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Connect • Chat • Friendship"
        subtitle.textSize = 16f
        subtitle.gravity = Gravity.CENTER
        subtitle.setTextColor(Color.DKGRAY)

        layout.addView(title)
        layout.addView(subtitle)

        addButton(layout, "🎲  RANDOM CHAT") {
            showMessage("Random Chat")
        }

        addButton(layout, "💬  FRIENDS CHAT") {
            showMessage("Friends Chat")
        }

        addButton(layout, "🎙️  VOICE CALL") {
            showMessage("Voice Call")
        }

        addButton(layout, "👩‍❤️‍👨  GENDER CONNECT") {
            showMessage("Gender Connect")
        }

        addButton(layout, "🖼️  GALLERY") {
            showMessage("Gallery")
        }

        addButton(layout, "⚙️  SETTINGS") {
            showMessage("Settings")
        }

        setContentView(layout)
    }

    private fun addButton(
        layout: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this)
        button.text = label
        button.textSize = 16f
        button.setTextColor(Color.WHITE)
        button.setBackgroundColor(blue)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            58
        )
        params.setMargins(0, 12, 0, 0)

        layout.addView(button, params)
        button.setOnClickListener { action() }
    }

    private fun showMessage(name: String) {
        Toast.makeText(
            this,
            "$name - Coming Soon ❤️",
            Toast.LENGTH_SHORT
        ).show()
    }
}
