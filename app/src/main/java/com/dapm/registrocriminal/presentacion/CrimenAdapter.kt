package com.dapm.registrocriminal.presentacion

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.dapm.registrocriminal.databinding.ItemCrimenBinding
import com.dapm.registrocriminal.model.Crimen

class CrimenAdapter(private val crimenes: List<Crimen>) : RecyclerView.Adapter<CrimenViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CrimenViewHolder {
        val binding = ItemCrimenBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CrimenViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CrimenViewHolder, position: Int) {
        holder.bind(crimenes[position])
    }

    override fun getItemCount(): Int = crimenes.size
}