package com.apex.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 20)
            setBackgroundColor(Color.rgb(8, 15, 30))
        }

        val title = TextView(this).apply {
            text = "◆ APEX AI"
            textSize = 29f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        val welcome = TextView(this).apply {
            text = "\nYour intelligence. Your future.\n\nHow can I help you today?"
            textSize = 20f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val input = EditText(this).apply {
            hint = "Ask APEX AI anything..."
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
        }

        val button = Button(this).apply {
            text = "Send"
            setOnClickListener {
                val question = input.text.toString()
                if (question.isNotBlank()) {
                    Toast.makeText(
                        this@MainActivity,
                        "AI connection will be added next.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(welcome)
        layout.addView(input)
        layout.addView(button)

        setContentView(layout)
    }
}
