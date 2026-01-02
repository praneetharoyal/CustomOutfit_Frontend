package com.simats.customoutfit

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class GenericItemAdapter(
    private var items: List<GenericItem>,
    private val onItemClick: (GenericItem) -> Unit
) : RecyclerView.Adapter<GenericItemAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivItem: ImageView = view.findViewById(R.id.ivFabric) // Reusing the same ID from item_fabric.xml
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvDetails: TextView = view.findViewById(R.id.tvDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_fabric, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name
        holder.tvDetails.text = if (item.category == "clothes") "${item.type} • $${item.price}" 
                               else "$${item.price}"

        val imageUrl = "https://6r9g8shz-80.inc1.devtunnels.ms/customoutfit/uploads/${item.image}"
        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(holder.ivItem)

        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount() = items.size

    fun updateData(newList: List<GenericItem>) {
        items = newList
        notifyDataSetChanged()
    }
}
