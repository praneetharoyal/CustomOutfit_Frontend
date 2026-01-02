package com.simats.customoutfit

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class AddClothesActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null
    private val selectedColors = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_clothes)

        val etClothName = findViewById<EditText>(R.id.etClothName)
        val etClothPrice = findViewById<EditText>(R.id.etClothPrice)
        val etClothType = findViewById<EditText>(R.id.etClothType)
        val etClothDesc = findViewById<EditText>(R.id.etClothDescription)
        val btnAdd = findViewById<Button>(R.id.btnAddCloth)
        val cardUpload = findViewById<CardView>(R.id.cardUpload)
        val chipGroupSizes = findViewById<ChipGroup>(R.id.chipGroupSizes)
        
        // Color Management
        val etColorInput = findViewById<EditText>(R.id.etColorInput)
        val btnAddColor = findViewById<Button>(R.id.btnAddColor)
        val chipGroupColors = findViewById<ChipGroup>(R.id.chipGroupColors)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        // Navigate to View All
        findViewById<TextView>(R.id.btnViewAllToggle).setOnClickListener {
            val intent = Intent(this, ViewItemsActivity::class.java)
            intent.putExtra("CATEGORY", "clothes")
            startActivity(intent)
        }

        // Add colors logic
        btnAddColor.setOnClickListener {
            val color = etColorInput.text.toString().trim()
            if (color.isNotEmpty() && !selectedColors.contains(color)) {
                selectedColors.add(color)
                addChipToGroup(color, chipGroupColors)
                etColorInput.text.clear()
            }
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
            val name = etClothName.text.toString().trim()
            val price = etClothPrice.text.toString().trim()
            
            // Collect selected sizes from ChipGroup
            val selectedSizes = mutableListOf<String>()
            for (i in 0 until chipGroupSizes.childCount) {
                val chip = chipGroupSizes.getChildAt(i) as Chip
                if (chip.isChecked) {
                    selectedSizes.add(chip.text.toString())
                }
            }

            if (selectedImageUri == null || name.isEmpty() || price.isEmpty() || selectedSizes.isEmpty()) {
                Toast.makeText(this, "Please select an image, enter name, price and at least one size", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Here you would upload to the server
            Toast.makeText(this, "Cloth Added with ${selectedSizes.size} sizes!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun addChipToGroup(color: String, chipGroup: ChipGroup) {
        val chip = Chip(this)
        chip.text = color
        chip.isCloseIconVisible = true
        chip.setOnCloseIconClickListener {
            chipGroup.removeView(chip)
            selectedColors.remove(color)
        }
        chipGroup.addView(chip)
    }
}
