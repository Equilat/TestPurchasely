package com.example.testpurchasely

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.testpurchasely.databinding.ItemLoremIpsumBinding
import com.example.testpurchasely.databinding.ItemPurchaselyWidgetBinding

class PurchaselyWidgetAdapter(
    private val itemCount: Int = 30,
    private val placementId: String = "widgetpageslistesPlacement"
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_PURCHASELY = 0
        private const val VIEW_TYPE_LOREM_IPSUM = 1
        
        // Position where the Purchasely widget will be placed (middle of the list)
        private const val PURCHASELY_POSITION = 15
    }

    private val loremIpsumText = """
        Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. 
        Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. 
        Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. 
        Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.
    """.trimIndent()

    override fun getItemViewType(position: Int): Int {
        return if (position == PURCHASELY_POSITION) {
            VIEW_TYPE_PURCHASELY
        } else {
            VIEW_TYPE_LOREM_IPSUM
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_PURCHASELY -> {
                val binding = ItemPurchaselyWidgetBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                PurchaselyWidgetViewHolder(binding)
            }
            VIEW_TYPE_LOREM_IPSUM -> {
                val binding = ItemLoremIpsumBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                LoremIpsumViewHolder(binding)
            }
            else -> throw IllegalArgumentException("Unknown view type: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder.itemViewType) {
            VIEW_TYPE_PURCHASELY -> {
                (holder as PurchaselyWidgetViewHolder).bind(position, placementId)
            }
            VIEW_TYPE_LOREM_IPSUM -> {
                (holder as LoremIpsumViewHolder).bind(position, loremIpsumText)
            }
        }
    }

    override fun getItemCount(): Int = itemCount
}



