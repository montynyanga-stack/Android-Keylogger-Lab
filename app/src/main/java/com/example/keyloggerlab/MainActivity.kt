
package com.example.keyloggerlab

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 40, 32, 32)
        }

        val title = TextView(this).apply {
            text = "Keyboard Monitoring Lab"
            textSize = 24f
            setTypeface(null, Typeface.BOLD)
        }

        val description = TextView(this).apply {
            text = "Enter sample text below to test keyboard input monitoring."
            textSize = 15f
        }

        val input = EditText(this).apply {
            hint = "Type sample text here"
            setSingleLine(false)
        }

        val button = Button(this).apply {
            text = "Record Test Input"
        }

        val output = TextView(this).apply {
            text = "Test results will appear here."
            textSize = 16f
        }

        button.setOnClickListener {
            output.text = "Recorded test input:\n${input.text}"
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(input)
        layout.addView(button)
        layout.addView(output)

        setContentView(layout)
    }
}
