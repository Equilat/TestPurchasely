package com.example.testpurchasely

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import com.example.testpurchasely.databinding.ItemPurchaselyWidgetBinding
import io.purchasely.ext.PLYPresentationProperties
import io.purchasely.ext.PLYPresentationType
import io.purchasely.ext.Purchasely

class PurchaselyWidgetViewHolder(
    private val binding: ItemPurchaselyWidgetBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(position: Int, placementId: String) {
        // Set the item index
        binding.purchaselyWidgetContainer.removeAllViews()
        binding.itemIndex.text = "Index: $position"

        // Fetch the presentation for the given placement
        Purchasely.fetchPresentation(placementId) { presentation, error ->

            if (error != null) {
                Log.e("Purchasely", "Error fetching presentation at position $position: $error")
                return@fetchPresentation
            }

            presentation?.let { plyPresentation ->
                when (presentation.type) {
                    PLYPresentationType.NORMAL,
                    PLYPresentationType.FALLBACK -> {
                        val purchaselyView = plyPresentation.buildView(
                            context = binding.purchaselyWidgetContainer.context,
                            properties = PLYPresentationProperties(
                                onClose = {
                                }
                            )
                        )
                        binding.purchaselyWidgetContainer.addView(purchaselyView)
                    }

                    else -> {
                        //No presentation, it means an error was triggered
                    }
                }
            }
        }
    }
}

