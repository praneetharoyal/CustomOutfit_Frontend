package com.simats.customoutfit

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecentOrdersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recent_orders)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        val rvOrders = findViewById<RecyclerView>(R.id.rvRecentOrders)
        rvOrders.layoutManager = LinearLayoutManager(this)

        // Using your existing RecentActivityItem and Adapter for now
        val list = listOf(
            RecentActivityItem("Order #101", "Booked Clothes by John"),
            RecentActivityItem("Custom #202", "Booked Customs by Alice"),
            RecentActivityItem("Order #103", "Booked Clothes by Emma"),
            RecentActivityItem("Order #104", "Booked Clothes by Sarah"),
            RecentActivityItem("Custom #205", "Booked Customs by Mike"),
            RecentActivityItem("Order #106", "Booked Clothes by Olivia"),
            RecentActivityItem("Order #107", "Booked Clothes by James"),
            RecentActivityItem("Custom #208", "Booked Customs by Sophia")
        )

        rvOrders.adapter = RecentActivityAdapter(list)
    }
}
