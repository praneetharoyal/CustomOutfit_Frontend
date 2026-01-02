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
import okhttp3.MediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.File
import java.io.FileOutputStream

class AddFabricsActivity : AppCompatActivity() {

    private var selectedImageUri: Uri? = null
    private val selectedColors = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_fabrics)

        val etFabricName = findViewById<EditText>(R.id.etFabricName)
        val etFabricPrice = findViewById<EditText>(R.id.etFabricPrice)
        val etFabricDescription = findViewById<EditText>(R.id.etFabricDescription)
        val btnAdd = findViewById<Button>(R.id.btnAddFabric)
        val cardUpload = findViewById<CardView>(R.id.cardUpload)
        
        // New Checkboxes
        val cbShort = findViewById<CheckBox>(R.id.cbShort)
        val cbKnee = findViewById<CheckBox>(R.id.cbKnee)
        val cbLong = findViewById<CheckBox>(R.id.cbLong)
        
        // Color Management
        val etColorInput = findViewById<EditText>(R.id.etColorInput)
        val btnAddColor = findViewById<Button>(R.id.btnAddColor)
        val chipGroupColors = findViewById<ChipGroup>(R.id.chipGroupColors)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        // Navigate to View All
        findViewById<TextView>(R.id.btnViewAllToggle).setOnClickListener {
            startActivity(Intent(this, ViewFabricsActivity::class.java))
        }

        // Logic to add color chips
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
            val name = etFabricName.text.toString().trim()
            val price = etFabricPrice.text.toString().trim()
            val desc = etFabricDescription.text.toString().trim()
            
            // Get selected lengths
            val lengths = mutableListOf<String>()
            if (cbShort.isChecked) lengths.add("Short")
            if (cbKnee.isChecked) lengths.add("Knee")
            if (cbLong.isChecked) lengths.add("Long")

            if (name.isEmpty() || price.isEmpty() || selectedImageUri == null || lengths.isEmpty()) {
                Toast.makeText(this, "Please fill name, price, select at least one length and an image", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val typeString = lengths.joinToString(", ")
            val colorString = selectedColors.joinToString(", ")

            uploadFabric(name, typeString, colorString, price, desc)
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

    private fun uploadFabric(name: String, type: String, colors: String, price: String, desc: String) {
        val file = uriToFile(selectedImageUri!!)
        
        val mediaTypeImage = MediaType.parse("image/*")
        val requestFile = RequestBody.create(mediaTypeImage, file)
        val body = MultipartBody.Part.createFormData("image", file.name, requestFile)

        val mediaTypeText = MediaType.parse("text/plain")
        val namePart = RequestBody.create(mediaTypeText, name)
        val typePart = RequestBody.create(mediaTypeText, type) // Lengths (Short, Knee, etc)
        val colorPart = RequestBody.create(mediaTypeText, colors) // Added colors
        val pricePart = RequestBody.create(mediaTypeText, price)
        val descPart = RequestBody.create(mediaTypeText, desc)

        // Combine info for backend if necessary
        val fullDesc = "Colors: $colors | $desc"
        val fullDescPart = RequestBody.create(mediaTypeText, fullDesc)

        ApiClient.apiService.addFabric(namePart, typePart, pricePart, fullDescPart, body)
            .enqueue(object : Callback<CommonResponse> {
                override fun onResponse(call: Call<CommonResponse>, response: Response<CommonResponse>) {
                    if (response.body()?.status == "success") {
                        Toast.makeText(this@AddFabricsActivity, "Fabric Added!", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@AddFabricsActivity, response.body()?.message ?: "Failed", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<CommonResponse>, t: Throwable) {
                    Toast.makeText(this@AddFabricsActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun uriToFile(uri: Uri): File {
        val inputStream = contentResolver.openInputStream(uri)
        val file = File(cacheDir, "temp_image_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(file)
        inputStream?.copyTo(outputStream)
        return file
    }
}
