package com.example.testpurchasely

import android.app.Application
import io.purchasely.ext.Purchasely
import io.purchasely.google.GoogleStore

class TestPurchaselyApplication : Application() {

    companion object {
        /**
         * Purchasely API key - set this before the Application is created
         * You can set this value from your MainActivity or a configuration file
         */
        var purchaselyApiKey: String? = "1f1e23fc-ccb2-4b8d-956d-c9c7f380702d"
        
        /**
         * Flag to track if Purchasely has been initialized
         */
        @Volatile
        var isPurchaselyInitialized: Boolean = false
            private set
        
        /**
         * Initialize Purchasely SDK
         */
        fun initializePurchasely(context: android.content.Context, apiKey: String) {
            if (!isPurchaselyInitialized) {
                Purchasely.Builder(context)
                    .apiKey(apiKey)
                    .stores(listOf(GoogleStore()))
                    .build()
                    .start { isConfigured, error ->
                        if (isConfigured) {
                            isPurchaselyInitialized = true
                            android.util.Log.d("Purchasely", "Purchasely initialized successfully")
                        } else {
                            android.util.Log.e("Purchasely", "Failed to initialize Purchasely", error)
                        }
                    }
            }
        }
    }

    override fun onCreate() {
        super.onCreate()

        purchaselyApiKey?.let { apiKey ->
            initializePurchasely(applicationContext, apiKey)
        } ?: run {
            android.util.Log.w("Purchasely", "Purchasely API key not set. Please set TestPurchaselyApplication.purchaselyApiKey before initialization.")
        }
    }
}

