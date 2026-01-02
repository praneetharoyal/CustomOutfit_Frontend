package com.simats.customoutfit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class BodyStatsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_body_stats)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener { finish() }

        // --- Navigation to Specific Management Screens ---
        
        findViewById<View>(R.id.cardSkinTone).setOnClickListener {
            openManageCategory("Skin Tones")
        }

        findViewById<View>(R.id.cardBodyShapes).setOnClickListener {
            openManageCategory("Body Shapes")
        }

        findViewById<View>(R.id.cardSizes).setOnClickListener {
            openManageCategory("Standard Sizes")
        }

        findViewById<View>(R.id.cardMeasurements).setOnClickListener {
            openManageCategory("Required Measurements")
        }
    }

    private fun openManageCategory(category: String) {
        val intent = Intent(this, ManageCategoryActivity::class.java)
        intent.putExtra("CATEGORY_NAME", category)
        startActivity(intent)
    }
}
