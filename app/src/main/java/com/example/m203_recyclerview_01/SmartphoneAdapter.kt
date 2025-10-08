package com.example.m203_recyclerview_01

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class SmartphoneAdapter(private val smartphones: List<Smartphone>) :
    RecyclerView.Adapter<SmartphoneAdapter.SmartphoneViewHolder>() {

    class SmartphoneViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageSmartphone: ImageView = view.findViewById(R.id.imageSmartphone)
        val textName: TextView = view.findViewById(R.id.textName)
        val textPrice: TextView = view.findViewById(R.id.textPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SmartphoneViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_smartphone, parent, false)
        return SmartphoneViewHolder(view)
    }

    override fun onBindViewHolder(holder: SmartphoneViewHolder, position: Int) {
        val smartphone = smartphones[position]
        holder.textName.text = smartphone.name
        holder.textPrice.text = "${smartphone.price} dh"

        Glide.with(holder.itemView.context)
            .load(smartphone.imageURL)
            .into(holder.imageSmartphone)
    }

    override fun getItemCount(): Int = smartphones.size
}
