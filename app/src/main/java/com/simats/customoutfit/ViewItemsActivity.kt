package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ViewItemsActivity : AppCompatActivity() {

    private lateinit var rvItems: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var adapter: GenericItemAdapter
    private lateinit var tvToolbarTitle: TextView
    private var itemList = mutableListOf<GenericItem>()
    private var category: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_fabrics)

        category = intent.getStringExtra("CATEGORY") ?: ""
        
        tvToolbarTitle = findViewById(R.id.tvViewItemsTitle)
        tvToolbarTitle.text = when(category) {
            "clothes" -> "All Clothes"
            "front_neck" -> "Front Neck Designs"
            "back_neck" -> "Back Neck Designs"
            "sleeves" -> "Sleeve Designs"
            else -> "Items"
        }

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }
        
        findViewById<TextView>(R.id.btnAddNewToggle).setOnClickListener {
            finish()
        }

        rvItems = findViewById(R.id.rvFabrics)
        etSearch = findViewById(R.id.etSearchFabrics)
        val btnGo = findViewById<Button>(R.id.btnSearchGo)
        
        rvItems.layoutManager = LinearLayoutManager(this)
        
        adapter = GenericItemAdapter(emptyList()) { item ->
            val intent = Intent(this, DetailedItemActivity::class.java)
            intent.putExtra("ID", item.id)
            intent.putExtra("NAME", item.name)
            intent.putExtra("TYPE", item.type)
            intent.putExtra("PRICE", item.price)
            intent.putExtra("DESC", item.description)
            intent.putExtra("IMAGE", item.image)
            intent.putExtra("CATEGORY", item.category)
            startActivity(intent)
        }
        rvItems.adapter = adapter

        btnGo.setOnClickListener { filter(etSearch.text.toString()) }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        loadItems()
    }

    override fun onResume() {
        super.onResume()
        loadItems()
    }

    private fun loadItems() {
        ApiClient.apiService.getItems(category).enqueue(object : Callback<ItemResponse> {
            override fun onResponse(call: Call<ItemResponse>, response: Response<ItemResponse>) {
                val result = response.body()
                if (result?.status == "success" && result.items != null) {
                    itemList = result.items.toMutableList()
                    adapter.updateData(itemList)
                }
            }
            override fun onFailure(call: Call<ItemResponse>, t: Throwable) {
                Toast.makeText(this@ViewItemsActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun filter(text: String) {
        val filteredList = itemList.filter { 
            it.name.contains(text, ignoreCase = true) || it.type.contains(text, ignoreCase = true)
        }
        adapter.updateData(filteredList)
    }
}
