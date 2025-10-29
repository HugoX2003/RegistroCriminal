package com.dapm.registrocriminal.presentacion

import android.view.View
import android.text.format.DateFormat
import androidx.recyclerview.widget.RecyclerView
import com.dapm.registrocriminal.databinding.ItemCrimenBinding
import com.dapm.registrocriminal.model.Crimen

class CrimenViewHolder(val binding: ItemCrimenBinding) : RecyclerView.ViewHolder(binding.root) {
    fun bind(crimen: Crimen) {
        binding.crimen = crimen
        binding.executePendingBindings()
    }
}