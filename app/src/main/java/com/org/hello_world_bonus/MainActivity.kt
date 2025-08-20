package com.org.hello_world_bonus

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.text.TextWatcher
import android.text.Editable
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var isTextColorChange = false
    private var isBackgroundColorChange = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val backgroundView = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.backgroundView)
        val button = findViewById<Button>(R.id.button)
        val button2 = findViewById<Button>(R.id.button2)
        val button3 = findViewById<Button>(R.id.button3)
        val editText = findViewById<EditText>(R.id.editTextText2)
        val textView = findViewById<TextView>(R.id.textView)

        button.setOnClickListener {
            val inputText = editText.text.toString()
            textView.text = inputText
        }

        button2.setOnClickListener{
            if (isBackgroundColorChange) {
                backgroundView.setBackgroundColor(ContextCompat.getColor(this, R.color.Indigo))
                isBackgroundColorChange = false
            } else {
                backgroundView.setBackgroundColor(ContextCompat.getColor(this, R.color.black))
                isBackgroundColorChange = true
            }
        }

        button3.setOnClickListener {
            if (isTextColorChange) {
                textView.setTextColor(ContextCompat.getColor(this, R.color.white))
                isTextColorChange = false
            } else {
                textView.setTextColor(ContextCompat.getColor(this, R.color.Red))
                isTextColorChange = true
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.backgroundView)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}