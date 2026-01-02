package com.simats.customoutfit

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailedItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fabric_details) // Reusing the same details layout

        val id = intent.getIntExtra("ID", -1)
        val name = intent.getStringExtra("NAME") ?: ""
        val type = intent.getStringExtra("TYPE") ?: ""
        val price = intent.getStringExtra("PRICE") ?: ""
        val desc = intent.getStringExtra("DESC") ?: ""
        val image = intent.getStringExtra("IMAGE") ?: ""
        val category = intent.getStringExtra("CATEGORY") ?: ""

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        val ivItem = findViewById<ImageView>(R.id.ivFabricDetails)
        val tvName = findViewById<TextView>(R.id.tvFabricNameDetails)
        val tvPrice = findViewById<TextView>(R.id.tvFabricPriceDetails)
        val tvType = findViewById<TextView>(R.id.tvFabricTypeDetails)
        val tvDesc = findViewById<TextView>(R.id.tvFabricDescDetails)

        tvName.text = name
        tvPrice.text = "$$price"
        tvType.text = type
        tvDesc.text = desc

        val imageUrl = "https://6r9g8shz-80.inc1.devtunnels.ms/customoutfit/uploads/$image"
        Glide.with(this).load(imageUrl).into(ivItem)

        findViewById<Button>(R.id.btnDeleteFabric).setOnClickListener {
            deleteItem(category, id)
        }

        findViewById<Button>(R.id.btnUpdateFabric).setOnClickListener {
            Toast.makeText(this, "Update for $category coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteItem(category: String, id: Int) {
        ApiClient.apiService.deleteItem(category, id).enqueue(object : Callback<CommonResponse> {
            override fun onResponse(call: Call<CommonResponse>, response: Response<CommonResponse>) {
                if (response.body()?.status == "success") {
                    Toast.makeText(this@DetailedItemActivity, "Deleted Successfully", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
            override fun onFailure(call: Call<CommonResponse>, t: Throwable) {
                Toast.makeText(this@DetailedItemActivity, "Error deleting", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
