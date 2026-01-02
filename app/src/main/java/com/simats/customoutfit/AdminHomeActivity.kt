package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AdminHomeActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val fullList = listOf(
        RecentActivityItem("Order #101", "Booked Clothes by John"),
        RecentActivityItem("Custom #202", "Booked Customs by Alice"),
        RecentActivityItem("Order #103", "Booked Clothes by Emma"),
        RecentActivityItem("Order #104", "Booked Clothes by Sarah"),
        RecentActivityItem("Custom #205", "Booked Customs by Mike"),
        RecentActivityItem("Order #106", "Booked Clothes by Olivia"),
        RecentActivityItem("Order #107", "Booked Clothes by James"),
        RecentActivityItem("Custom #208", "Booked Customs by Sophia")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_home)

        // --- PRODUCT MANAGEMENT ---
        findViewById<View>(R.id.cardAddFabrics).setOnClickListener {
            startActivity(Intent(this, AddFabricsActivity::class.java))
        }

        findViewById<View>(R.id.cardAddClothes).setOnClickListener {
            startActivity(Intent(this, AddClothesActivity::class.java))
        }

        findViewById<View>(R.id.cardMeasurements).setOnClickListener {
            startActivity(Intent(this, BodyStatsActivity::class.java))
        }

        // --- DESIGN LIBRARY ---
        findViewById<View>(R.id.cardKurtis).setOnClickListener {
            startActivity(Intent(this, AddKurtisActivity::class.java))
        }

        findViewById<View>(R.id.cardBlouses).setOnClickListener {
            Toast.makeText(this, "Blouses Library coming soon!", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.cardDupattas).setOnClickListener {
            Toast.makeText(this, "Dupattas Library coming soon!", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.cardSkirts).setOnClickListener {
            Toast.makeText(this, "Skirts Library coming soon!", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.cardCoords).setOnClickListener {
            Toast.makeText(this, "Co-ords Library coming soon!", Toast.LENGTH_SHORT).show()
        }

        findViewById<View>(R.id.cardDresses).setOnClickListener {
            Toast.makeText(this, "Dresses Library coming soon!", Toast.LENGTH_SHORT).show()
        }

        // --- OPERATIONS ---
        findViewById<View>(R.id.cardBookings).setOnClickListener {
            startActivity(Intent(this, OverallBookingsActivity::class.java))
        }
        
        findViewById<View>(R.id.cardRevenue).setOnClickListener {
            startActivity(Intent(this, RevenueActivity::class.java))
        }

        // --- BOTTOM NAVIGATION ---
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            // Already on Home
        }

        findViewById<LinearLayout>(R.id.navBookedClothes).setOnClickListener {
            val intent = Intent(this, OverallBookingsActivity::class.java)
            intent.putExtra("FILTER_TYPE", "Clothes")
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navBookedCustoms).setOnClickListener {
            val intent = Intent(this, OverallBookingsActivity::class.java)
            intent.putExtra("FILTER_TYPE", "Customs")
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // --- RECENT ACTIVITY LIST ---
        recyclerView = findViewById(R.id.recyclerRecentActivity)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.isNestedScrollingEnabled = false

        updateList(fullList.take(3))

        val btnViewAll = findViewById<TextView>(R.id.btnViewAll)
        btnViewAll.setOnClickListener {
            if (btnViewAll.text == "View All") {
                updateList(fullList)
                btnViewAll.text = "View Less"
            } else {
                updateList(fullList.take(3))
                btnViewAll.text = "View All"
            }
        }
    }

    private fun updateList(list: List<RecentActivityItem>) {
        recyclerView.adapter = RecentActivityAdapter(list)
    }
}
