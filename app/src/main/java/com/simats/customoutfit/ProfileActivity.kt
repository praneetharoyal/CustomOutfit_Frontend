package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Bottom Navigation Logic
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            val intent = Intent(this, AdminHomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        findViewById<LinearLayout>(R.id.navBookedClothes).setOnClickListener {
            val intent = Intent(this, OverallBookingsActivity::class.java)
            intent.putExtra("FILTER_TYPE", "Clothes")
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navBookedCustoms).setOnClickListener {
            val intent = Intent(this, OverallBookingsActivity::class.java)
            intent.putExtra("FILTER_TYPE", "Customs")
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            // Already on Profile
        }

        // Profile Menu Actions
        findViewById<LinearLayout>(R.id.btnEditProfile).setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnChangePassword).setOnClickListener {
            // Re-using Edit Profile for password or creating a simpler one
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnLogout).setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
