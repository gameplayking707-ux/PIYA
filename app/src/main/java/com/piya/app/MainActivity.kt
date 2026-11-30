
package com.piya.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLogin()
    }

    private fun showLogin() {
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

        val register = Button(this)
        register.text = "CREATE ACCOUNT"

        login.setOnClickListener {
            Toast.makeText(this, "Login setup coming soon!", Toast.LENGTH_SHORT).show()
        }

        register.setOnClickListener {
            showRegister()
        }

        layout.addView(title)
        layout.addView(email)
        layout.addView(password)
        layout.addView(login)
        layout.addView(register)

        setContentView(layout)
    }

    private fun showRegister() {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)

        val title = TextView(this)
        title.text = "PIYA REGISTER ❤️"
        title.textSize = 28f

        val name = EditText(this)
        name.hint = "Your name"

        val email = EditText(this)
        email.hint = "Email"

        val password = EditText(this)
        password.hint = "Create password"
        password.inputType = 129

        val create = Button(this)
        create.text = "REGISTER"

        val back = Button(this)
        back.text = "BACK TO LOGIN"

        create.setOnClickListener {
            Toast.makeText(this, "Account registration setup coming soon!", Toast.LENGTH_LONG).show()
        }

        back.setOnClickListener {
            showLogin()
        }

        layout.addView(title)
        layout.addView(name)
        layout.addView(email)
        layout.addView(password)
        layout.addView(create)
        layout.addView(back)

        setContentView(layout)
    }
}
