package com.piya.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "PIYA ❤️"
        title.textSize = 36f
        title.setTextColor(Color.BLUE)
        title.gravity = Gravity.CENTER

        val email = EditText(this)
        email.hint = "Enter your email"

        val password = EditText(this)
        password.hint = "Enter password"
        password.inputType = 129

        val login = Button(this)
        login.text = "LOGIN"

        layout.addView(title)
        layout.addView(email)
        layout.addView(password)
        layout.addView(login)

        setContentView(layout)
    }
}
