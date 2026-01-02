package com.simats.customoutfit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChangePasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val etCurrentPassword = findViewById<EditText>(R.id.etCurrentPassword)
        val etNewPassword = findViewById<EditText>(R.id.etNewPassword)
        val btnConfirm = findViewById<Button>(R.id.btnConfirm)

        btnBack.setOnClickListener { finish() }

        btnConfirm.setOnClickListener {
            val current = etCurrentPassword.text.toString().trim()
            val new = etNewPassword.text.toString().trim()

            if (current.isEmpty() || new.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Logic to update password via API would go here
            Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
