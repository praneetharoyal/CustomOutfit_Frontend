package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddBackNecksActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_back_necks)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<TextView>(R.id.btnViewAllToggle).setOnClickListener {
            val intent = Intent(this, ViewItemsActivity::class.java)
            intent.putExtra("CATEGORY", "back_neck")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnAddDesign).setOnClickListener {
            Toast.makeText(this, "Back Neck Design Added!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
