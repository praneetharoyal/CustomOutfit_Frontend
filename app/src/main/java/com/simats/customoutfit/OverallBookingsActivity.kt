package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class OverallBookingsActivity : AppCompatActivity() {

    private lateinit var rvBookings: RecyclerView
    private lateinit var tvTitle: TextView
    private var currentFilterType: String? = null
    
    private val allBookings = listOf(
        Booking("1", "Sarah Johnson", "Custom Dress Design", "Pending", "Today, 2:00 PM", "150.00", "9876543210", "123 Main St", "Silk fabric with lace detail"),
        Booking("2", "Mike Chen", "Suit Alteration", "Confirmed", "Today, 4:30 PM", "45.00", "9876543211", "456 Oak Ave", "Shorten sleeves and pants"),
        Booking("3", "Emma Wilson", "Wedding Gown Fitting", "Completed", "Yesterday", "300.00", "9876543212", "789 Pine Rd", "Final fitting for bridal gown"),
        Booking("4", "James Miller", "Shirt Tailoring", "Cancelled", "Yesterday", "25.00", "9876543213", "321 Elm St", "Slim fit conversion"),
        Booking("5", "Lisa Anderson", "Fabric Consultation", "Completed", "Oct 24, 2023", "0.00", "9876543214", "654 Maple Dr", "Advice on winter fabrics")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_overall_bookings)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }
        tvTitle = findViewById(R.id.tvOverallBookingsTitle)
        
        currentFilterType = intent.getStringExtra("FILTER_TYPE")

        rvBookings = findViewById(R.id.rvBookings)
        rvBookings.layoutManager = LinearLayoutManager(this)

        setupTabs()
        
        if (currentFilterType == "Clothes") {
            tvTitle.text = "Booked Clothes"
        } else if (currentFilterType == "Customs") {
            tvTitle.text = "Booked Customs"
        }
        
        applyFilters("All")
    }

    private fun setupTabs() {
        val tabAll = findViewById<TextView>(R.id.tabAll)
        val tabPending = findViewById<TextView>(R.id.tabPending)
        val tabConfirmed = findViewById<TextView>(R.id.tabConfirmed)
        val tabCompleted = findViewById<TextView>(R.id.tabCompleted)

        val tabs = listOf(tabAll, tabPending, tabConfirmed, tabCompleted)

        tabAll.setOnClickListener {
            updateTabStyles(tabAll, tabs)
            applyFilters("All")
        }
        tabPending.setOnClickListener {
            updateTabStyles(tabPending, tabs)
            applyFilters("Pending")
        }
        tabConfirmed.setOnClickListener {
            updateTabStyles(tabConfirmed, tabs)
            applyFilters("Confirmed")
        }
        tabCompleted.setOnClickListener {
            updateTabStyles(tabCompleted, tabs)
            applyFilters("Completed")
        }
    }

    private fun applyFilters(status: String) {
        var list = allBookings
        
        // First apply the type filter from bottom nav
        if (currentFilterType == "Clothes") {
            list = list.filter { it.serviceType.contains("Suit", true) || it.serviceType.contains("Shirt", true) || it.serviceType.contains("Tailoring", true) }
        } else if (currentFilterType == "Customs") {
            list = list.filter { it.serviceType.contains("Custom", true) || it.serviceType.contains("Wedding", true) }
        }
        
        // Then apply status filter
        if (status != "All") {
            list = list.filter { it.status == status }
        }
        
        showBookings(list)
    }

    private fun updateTabStyles(selected: TextView, allTabs: List<TextView>) {
        for (tab in allTabs) {
            if (tab == selected) {
                tab.setBackgroundResource(R.drawable.btn_pink_round)
                tab.setTextColor(resources.getColor(android.R.color.white))
            } else {
                tab.setBackgroundResource(R.drawable.edit_bg)
                tab.setTextColor(resources.getColor(android.R.color.darker_gray))
            }
        }
    }

    private fun showBookings(list: List<Booking>) {
        rvBookings.adapter = BookingAdapter(list) { booking ->
            val intent = Intent(this, BookingDetailsActivity::class.java)
            intent.putExtra("customerName", booking.customerName)
            intent.putExtra("serviceType", booking.serviceType)
            intent.putExtra("status", booking.status)
            intent.putExtra("date", booking.date)
            intent.putExtra("amount", booking.amount)
            intent.putExtra("phone", booking.phone)
            intent.putExtra("address", booking.address)
            intent.putExtra("description", booking.description)
            startActivity(intent)
        }
    }
}
