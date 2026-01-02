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

class FabricDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fabric_details)

        val fabricId = intent.getIntExtra("fabric_id", -1)
        val name = intent.getStringExtra("name") ?: ""
        val type = intent.getStringExtra("type") ?: ""
        val price = intent.getStringExtra("price") ?: ""
        val desc = intent.getStringExtra("description") ?: ""
        val image = intent.getStringExtra("image") ?: ""

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        val ivFabric = findViewById<ImageView>(R.id.ivFabricDetails)
        val tvName = findViewById<TextView>(R.id.tvFabricNameDetails)
        val tvPrice = findViewById<TextView>(R.id.tvFabricPriceDetails)
        val tvType = findViewById<TextView>(R.id.tvFabricTypeDetails)
        val tvDesc = findViewById<TextView>(R.id.tvFabricDescDetails)

        tvName.text = name
        tvPrice.text = "$$price / meter"
        tvType.text = type
        tvDesc.text = desc

        val imageUrl = "https://6r9g8shz-80.inc1.devtunnels.ms/customoutfit/uploads/$image"
        Glide.with(this).load(imageUrl).into(ivFabric)

        findViewById<Button>(R.id.btnDeleteFabric).setOnClickListener {
            deleteFabric(fabricId)
        }

        findViewById<Button>(R.id.btnUpdateFabric).setOnClickListener {
            Toast.makeText(this, "Update feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteFabric(id: Int) {
        ApiClient.apiService.deleteFabric(id).enqueue(object : Callback<CommonResponse> {
            override fun onResponse(call: Call<CommonResponse>, response: Response<CommonResponse>) {
                if (response.body()?.status == "success") {
                    Toast.makeText(this@FabricDetailsActivity, "Deleted Successfully", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
            override fun onFailure(call: Call<CommonResponse>, t: Throwable) {
                Toast.makeText(this@FabricDetailsActivity, "Error deleting", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
