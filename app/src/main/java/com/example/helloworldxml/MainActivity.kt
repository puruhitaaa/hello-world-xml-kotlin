package com.example.helloworldxml

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private var tapCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        val helloText = findViewById<TextView>(R.id.helloText)
        val actionButton = findViewById<Button>(R.id.actionButton)

        // Set button click listener
        actionButton.setOnClickListener {
            tapCount++
            helloText.text = when (tapCount) {
                1 -> "Hello, Kotlin!"
                2 -> "Hello, Android!"
                3 -> "Hello, XML Layouts!"
                else -> "Tapped $tapCount times!"
            }
        }
    }
}