package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddFrontNecksActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_front_necks)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<TextView>(R.id.btnViewAllToggle).setOnClickListener {
            val intent = Intent(this, ViewItemsActivity::class.java)
            intent.putExtra("CATEGORY", "front_neck")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnAddDesign).setOnClickListener {
            Toast.makeText(this, "Front Neck Design Added!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
