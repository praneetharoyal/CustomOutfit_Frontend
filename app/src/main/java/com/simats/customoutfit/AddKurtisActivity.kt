package com.simats.customoutfit

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AddKurtisActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null
    
    private lateinit var layoutAddNew: View
    private lateinit var layoutViewAll: View
    private lateinit var btnAddNewToggle: TextView
    private lateinit var btnViewAllToggle: TextView
    private lateinit var layoutSleeveDetail: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_kurtis)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        // --- Tab Switching Logic ---
        layoutAddNew = findViewById(R.id.layoutAddNew)
        layoutViewAll = findViewById(R.id.layoutViewAll)
        btnAddNewToggle = findViewById(R.id.btnAddNewToggle)
        btnViewAllToggle = findViewById(R.id.btnViewAllToggle)

        btnAddNewToggle.setOnClickListener { showAddNew() }
        btnViewAllToggle.setOnClickListener { showViewAll() }

        // --- Add New Form Logic ---
        val etDesignType = findViewById<EditText>(R.id.etDesignType)
        val etDesignsCategory = findViewById<EditText>(R.id.etDesignsCategory)
        val etSleeveDetail = findViewById<EditText>(R.id.etSleeveDetail)
        layoutSleeveDetail = findViewById(R.id.layoutSleeveDetail)
        val btnAdd = findViewById<Button>(R.id.btnAddDesign)
        val cardUpload = findViewById<CardView>(R.id.cardUpload)
        
        // Designs Category Picker
        etDesignsCategory.setOnClickListener {
            val options = arrayOf("Front Neck", "Back Neck", "Sleeves")
            AlertDialog.Builder(this)
                .setTitle("Select Design Category")
                .setItems(options) { _, which ->
                    val selected = options[which]
                    etDesignsCategory.setText(selected)
                    
                    // Show sleeve length options only if "Sleeves" is selected
                    if (selected == "Sleeves") {
                        layoutSleeveDetail.visibility = View.VISIBLE
                    } else {
                        layoutSleeveDetail.visibility = View.GONE
                        etSleeveDetail.text.clear()
                    }
                }.show()
        }

        // Sleeves Length Picker
        etSleeveDetail.setOnClickListener {
            val options = arrayOf("No Sleeves", "mini sleeves", "Half sleeves", "3/4 sleeves", "3/6 sleeves", "Full Sleeves")
            showPicker("Select Sleeve Length", options, etSleeveDetail)
        }

        // Image Selection
        val pickImage = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                selectedImageUri = result.data?.data
                Toast.makeText(this, "Image Selected", Toast.LENGTH_SHORT).show()
            }
        }

        cardUpload.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImage.launch(intent)
        }

        btnAdd.setOnClickListener {
            if (selectedImageUri == null || etDesignType.text.isEmpty() || etDesignsCategory.text.isEmpty()) {
                Toast.makeText(this, "Please fill required fields and select an image", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            if (etDesignsCategory.text.toString() == "Sleeves" && etSleeveDetail.text.isEmpty()) {
                Toast.makeText(this, "Please select sleeve length", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Design Added Successfully!", Toast.LENGTH_SHORT).show()
            showViewAll()
        }

        // --- View All Section ---
        val rvKurtis = findViewById<RecyclerView>(R.id.rvKurtis)
        rvKurtis.layoutManager = LinearLayoutManager(this)
    }

    private fun showAddNew() {
        layoutAddNew.visibility = View.VISIBLE
        layoutViewAll.visibility = View.GONE
        btnAddNewToggle.setBackgroundResource(android.R.color.white)
        btnAddNewToggle.setTextColor(0xFFEC407A.toInt())
        btnViewAllToggle.setBackgroundColor(0x00000000)
        btnViewAllToggle.setTextColor(0xFF6C757D.toInt())
    }

    private fun showViewAll() {
        layoutAddNew.visibility = View.GONE
        layoutViewAll.visibility = View.VISIBLE
        btnViewAllToggle.setBackgroundResource(android.R.color.white)
        btnViewAllToggle.setTextColor(0xFFEC407A.toInt())
        btnAddNewToggle.setBackgroundColor(0x00000000)
        btnAddNewToggle.setTextColor(0xFF6C757D.toInt())
    }

    private fun showPicker(title: String, options: Array<String>, target: EditText) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setItems(options) { _, which ->
                target.setText(options[which])
            }.show()
    }
}
