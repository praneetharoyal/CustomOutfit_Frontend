package com.simats.customoutfit

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity

class RevenueActivity : AppCompatActivity() {

    private lateinit var tvTotalRevenue: TextView
    private lateinit var tvTotalOrders: TextView
    private lateinit var tvAvgOrder: TextView
    private lateinit var tvTrendTitle: TextView
    private lateinit var pbCustom: ProgressBar
    private lateinit var pbSales: ProgressBar
    private lateinit var tvCustomPercent: TextView
    private lateinit var tvSalesPercent: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_revenue)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        tvTotalRevenue = findViewById(R.id.tvTotalRevenue)
        tvTotalOrders = findViewById(R.id.tvTotalOrders)
        tvAvgOrder = findViewById(R.id.tvAvgOrder)
        tvTrendTitle = findViewById(R.id.tvTrendTitle)
        pbCustom = findViewById(R.id.pbCustom)
        pbSales = findViewById(R.id.pbSales)
        tvCustomPercent = findViewById(R.id.tvCustomPercent)
        tvSalesPercent = findViewById(R.id.tvSalesPercent)

        setupTabs()
        updateDataForCategory("Daily") // Initial data
    }

    private fun setupTabs() {
        val tabs = listOf(
            findViewById<TextView>(R.id.tabDaily),
            findViewById<TextView>(R.id.tabWeekly),
            findViewById<TextView>(R.id.tabMonthly),
            findViewById<TextView>(R.id.tabYearly),
            findViewById<TextView>(R.id.tabAllTime)
        )

        tabs.forEach { tab ->
            tab.setOnClickListener {
                updateTabUI(tab, tabs)
                updateDataForCategory(tab.text.toString())
            }
        }
    }

    private fun updateTabUI(selected: TextView, allTabs: List<TextView>) {
        allTabs.forEach { tab ->
            if (tab == selected) {
                tab.setBackgroundResource(R.drawable.btn_pink_round)
                tab.setTextColor(resources.getColor(android.R.color.white))
            } else {
                tab.setBackground(null)
                tab.setTextColor(resources.getColor(android.R.color.darker_gray))
            }
        }
    }

    private fun updateDataForCategory(category: String) {
        tvTrendTitle.text = "Revenue Trend ($category)"
        
        when (category) {
            "Daily" -> {
                tvTotalRevenue.text = "₹1,240.50"
                tvTotalOrders.text = "12"
                tvAvgOrder.text = "₹103.37"
                updateProgress(65, 35)
            }
            "Weekly" -> {
                tvTotalRevenue.text = "₹8,540.00"
                tvTotalOrders.text = "84"
                tvAvgOrder.text = "₹101.66"
                updateProgress(70, 30)
            }
            "Monthly" -> {
                tvTotalRevenue.text = "₹32,150.25"
                tvTotalOrders.text = "312"
                tvAvgOrder.text = "₹103.04"
                updateProgress(60, 40)
            }
            "Yearly" -> {
                tvTotalRevenue.text = "₹385,400.00"
                tvTotalOrders.text = "3,745"
                tvAvgOrder.text = "₹102.91"
                updateProgress(55, 45)
            }
            "All Time" -> {
                tvTotalRevenue.text = "₹1,240,500.00"
                tvTotalOrders.text = "12,050"
                tvAvgOrder.text = "₹102.94"
                updateProgress(65, 35)
            }
        }
    }

    private fun updateProgress(custom: Int, sales: Int) {
        pbCustom.progress = custom
        pbSales.progress = sales
        tvCustomPercent.text = "$custom%"
        tvSalesPercent.text = "$sales%"
    }
}
