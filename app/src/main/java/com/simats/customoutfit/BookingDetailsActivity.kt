package com.simats.customoutfit

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class BookingDetailsActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_details)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        val name = intent.getStringExtra("customerName")
        val phone = intent.getStringExtra("phone")
        val address = intent.getStringExtra("address")
        val service = intent.getStringExtra("serviceType")
        val status = intent.getStringExtra("status")
        val date = intent.getStringExtra("date")
        val amount = intent.getStringExtra("amount")
        val desc = intent.getStringExtra("description")

        findViewById<TextView>(R.id.tvDetailName).text = name
        findViewById<TextView>(R.id.tvDetailPhone).text = phone
        findViewById<TextView>(R.id.tvDetailAddress).text = address
        findViewById<TextView>(R.id.tvDetailService).text = service
        findViewById<TextView>(R.id.tvDetailDate).text = date
        findViewById<TextView>(R.id.tvDetailAmount).text = "$$amount"
        findViewById<TextView>(R.id.tvDetailDescription).text = desc
        
        tvStatus = findViewById(R.id.tvDetailStatus)
        tvStatus.text = status
        updateStatusColor(status ?: "Pending")

        findViewById<Button>(R.id.btnUpdateStatus).setOnClickListener {
            showStatusUpdateDialog()
        }
    }

    private fun showStatusUpdateDialog() {
        val statuses = arrayOf("Pending", "Confirmed", "Completed", "Cancelled")
        
        AlertDialog.Builder(this)
            .setTitle("Update Booking Status")
            .setItems(statuses) { _, which ->
                val newStatus = statuses[which]
                tvStatus.text = newStatus
                updateStatusColor(newStatus)
                // In a real app, you would call an API here to update the database
                Toast.makeText(this, "Status updated to $newStatus", Toast.LENGTH_SHORT).show()
            }
            .show()
    }

    private fun updateStatusColor(status: String) {
        when (status) {
            "Pending" -> tvStatus.setTextColor(0xFFFF9800.toInt())
            "Confirmed" -> tvStatus.setTextColor(0xFF2196F3.toInt())
            "Completed" -> tvStatus.setTextColor(0xFF4CAF50.toInt())
            "Cancelled" -> tvStatus.setTextColor(0xFFF44336.toInt())
        }
    }
}
