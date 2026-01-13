package com.example.testpurchasely

import androidx.recyclerview.widget.RecyclerView
import com.example.testpurchasely.databinding.ItemLoremIpsumBinding

class LoremIpsumViewHolder(
    private val binding: ItemLoremIpsumBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(position: Int, loremIpsumText: String) {
        // Set the item index
        binding.itemIndex.text = "Index: $position"
        
        // Set the lorem ipsum text
        binding.loremIpsumText.text = loremIpsumText
    }
}

