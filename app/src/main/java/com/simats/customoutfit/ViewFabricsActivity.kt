package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.inputmethod.EditorInfo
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

class ViewFabricsActivity : AppCompatActivity() {

    private lateinit var rvFabrics: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var adapter: FabricAdapter
    private var fabricList = mutableListOf<Fabric>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_fabrics)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }
        
        findViewById<TextView>(R.id.btnAddNewToggle).setOnClickListener {
            finish() // Goes back to AddFabricsActivity
        }

        rvFabrics = findViewById(R.id.rvFabrics)
        etSearch = findViewById(R.id.etSearchFabrics)
        val btnGo = findViewById<Button>(R.id.btnSearchGo)
        
        rvFabrics.layoutManager = LinearLayoutManager(this)
        
        adapter = FabricAdapter(emptyList()) { fabric ->
            val intent = Intent(this, FabricDetailsActivity::class.java)
            intent.putExtra("fabric_id", fabric.id)
            intent.putExtra("name", fabric.name)
            intent.putExtra("type", fabric.type)
            intent.putExtra("price", fabric.price)
            intent.putExtra("description", fabric.description)
            intent.putExtra("image", fabric.image)
            startActivity(intent)
        }
        rvFabrics.adapter = adapter

        // Search when "GO" button is clicked
        btnGo.setOnClickListener {
            filter(etSearch.text.toString())
        }

        // Search when "Search" icon on keyboard is pressed
        etSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                filter(etSearch.text.toString())
                true
            } else {
                false
            }
        }

        // Real-time filtering as you type
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        loadFabrics()
    }

    override fun onResume() {
        super.onResume()
        loadFabrics() // Refresh list when returning from details
    }

    private fun loadFabrics() {
        ApiClient.apiService.getFabrics().enqueue(object : Callback<FabricResponse> {
            override fun onResponse(call: Call<FabricResponse>, response: Response<FabricResponse>) {
                val result = response.body()
                if (result?.status == "success" && result.fabrics != null) {
                    fabricList = result.fabrics.toMutableList()
                    adapter.updateData(fabricList)
                }
            }
            override fun onFailure(call: Call<FabricResponse>, t: Throwable) {
                Toast.makeText(this@ViewFabricsActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun filter(text: String) {
        val filteredList = fabricList.filter { 
            it.name.contains(text, ignoreCase = true) || it.type.contains(text, ignoreCase = true)
        }
        adapter.updateData(filteredList)
    }
}
