package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val btnBack = findViewById<ImageView>(R.id.ivBack)
        val tvSignUp = findViewById<TextView>(R.id.tvSignUp)
        val btnGoogle = findViewById<Button>(R.id.btnLoginGoogle)

        // Back button
        btnBack.setOnClickListener { finish() }

        // Go to Signup
        tvSignUp.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // Google Login Placeholder
        btnGoogle.setOnClickListener {
            Toast.makeText(this, "Opening Google Accounts...", Toast.LENGTH_SHORT).show()
        }

        loginBtn.setOnClickListener {
            val emailText = email.text.toString().trim()
            val passText = password.text.toString().trim()

            if (emailText.isEmpty() || passText.isEmpty()) {
                Toast.makeText(this, "Enter email & password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            ApiClient.apiService.login(emailText, passText)
                .enqueue(object : Callback<LoginResponse> {
                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {
                        val result = response.body()
                        if (result?.status == "success") {
                            val userType = result.user?.user_type ?: "user"
                            val intent = if (userType == "admin") {
                                Intent(this@LoginActivity, AdminHomeActivity::class.java)
                            } else {
                                Intent(this@LoginActivity, MainActivity::class.java)
                            }
                            startActivity(intent)
                            finish()
                        }
                        else {
                            Toast.makeText(this@LoginActivity, result?.message ?: "Error", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                        Toast.makeText(this@LoginActivity, t.message, Toast.LENGTH_SHORT).show()
                    }
                })
        }
    }
}
