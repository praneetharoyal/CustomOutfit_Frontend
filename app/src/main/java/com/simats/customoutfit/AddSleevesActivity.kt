package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddSleevesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_sleeves)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        // --- View All Logic ---
        findViewById<TextView>(R.id.btnViewAllToggle).setOnClickListener {
            val intent = Intent(this, ViewItemsActivity::class.java)
            intent.putExtra("CATEGORY", "sleeves")
            startActivity(intent)
        }

        val spinnerSleeveType = findViewById<Spinner>(R.id.spinnerSleeveType)
        val sleeveOptions = arrayOf("No Sleeves", "Half Sleeves", "3/4 Sleeves", "3/6 Sleeves", "Full Sleeves")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, sleeveOptions)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerSleeveType.adapter = adapter

        findViewById<Button>(R.id.btnAddSleeve).setOnClickListener {
            val selectedType = spinnerSleeveType.selectedItem.toString()
            Toast.makeText(this, "Sleeve Design ($selectedType) Added!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
