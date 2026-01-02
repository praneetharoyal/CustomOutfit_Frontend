package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val btnGetStarted = findViewById<Button>(R.id.btnGetStarted)
        val loginText = findViewById<TextView>(R.id.loginText)

        btnGetStarted.setOnClickListener {
             startActivity(Intent(this, SignupActivity::class.java))
        }

        loginText.setOnClickListener {
             startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}
