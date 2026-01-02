package com.simats.customoutfit

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Simple initialization to prevent crashes
        val welcomeText = findViewById<TextView>(R.id.tvWelcome) ?: return
        welcomeText.text = "Welcome to Custom Outfit!"
    }
}
