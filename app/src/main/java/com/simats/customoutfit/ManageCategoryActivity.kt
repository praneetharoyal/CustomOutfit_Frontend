package com.simats.customoutfit

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ManageCategoryActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null
    private lateinit var categoryName: String
    
    private lateinit var layoutAddNew: View
    private lateinit var layoutViewAll: View
    private lateinit var btnAddNewToggle: TextView
    private lateinit var btnViewAllToggle: TextView
    private lateinit var tvTitle: TextView
    private lateinit var etExtraInfo: EditText
    private lateinit var tvExtraLabel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manage_category)

        categoryName = intent.getStringExtra("CATEGORY_NAME") ?: "Manage"
        
        tvTitle = findViewById(R.id.tvCategoryTitle)
        tvTitle.text = "Manage $categoryName"

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        // --- Tab Switching ---
        layoutAddNew = findViewById(R.id.layoutAddNew)
        layoutViewAll = findViewById(R.id.layoutViewAll)
        btnAddNewToggle = findViewById(R.id.btnAddNewToggle)
        btnViewAllToggle = findViewById(R.id.btnViewAllToggle)

        btnAddNewToggle.setOnClickListener { showAddNew() }
        btnViewAllToggle.setOnClickListener { showViewAll() }

        // --- Add New Form ---
        val etName = findViewById<EditText>(R.id.etName)
        etExtraInfo = findViewById(R.id.etExtraInfo)
        tvExtraLabel = findViewById(R.id.tvExtraLabel)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val cardUpload = findViewById<CardView>(R.id.cardUpload)

        // Customizing UI based on category
        when (categoryName) {
            "Skin Tones" -> {
                tvExtraLabel.text = "Color Hex Code"
                etExtraInfo.hint = "e.g. #F5CBA7"
                cardUpload.visibility = View.GONE
            }
            "Body Shapes" -> {
                tvExtraLabel.text = "Shape Description"
                etExtraInfo.hint = "e.g. Wider hips, narrow waist"
                cardUpload.visibility = View.VISIBLE
            }
            "Standard Sizes" -> {
                tvExtraLabel.text = "Size Dimension (Optional)"
                etExtraInfo.hint = "e.g. Chest 34-36"
                cardUpload.visibility = View.GONE
            }
            "Required Measurements" -> {
                tvExtraLabel.text = "Measurement Title"
                etExtraInfo.hint = "e.g. Shoulder to Floor"
                cardUpload.visibility = View.GONE // Removed image upload for measurements
            }
        }

        // Image Selection
        val pickImage = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                selectedImageUri = result.data?.data
                Toast.makeText(this, "Icon Selected", Toast.LENGTH_SHORT).show()
            }
        }

        cardUpload.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImage.launch(intent)
        }

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, "$categoryName added successfully!", Toast.LENGTH_SHORT).show()
            showViewAll()
        }

        // --- View All ---
        val rvItems = findViewById<RecyclerView>(R.id.rvItems)
        rvItems.layoutManager = LinearLayoutManager(this)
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
}
