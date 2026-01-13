package com.example.testpurchasely

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Set your Purchasely API key here
        // TODO: Replace with your actual API key
        TestPurchaselyApplication.purchaselyApiKey = ""
        
        // Initialize Purchasely if API key is set and not already initialized
        TestPurchaselyApplication.purchaselyApiKey?.let { apiKey ->
            TestPurchaselyApplication.initializePurchasely(applicationContext, apiKey)
        }
        
        setContentView(R.layout.activity_main)
        
        // Set up RecyclerView with Purchasely widgets
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = PurchaselyWidgetAdapter(
            itemCount = 30,
            placementId = "" // TODO: Add placement id here
        )
        
        // Handle window insets to respect system bars
        // The action bar is automatically handled by the theme
        ViewCompat.setOnApplyWindowInsetsListener(recyclerView) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(
                bottom = systemBars.bottom
            )
            insets
        }
    }
}

