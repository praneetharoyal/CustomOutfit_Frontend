package com.simats.customoutfit

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class FabricAdapter(
    private var fabrics: List<Fabric>,
    private val onItemClick: (Fabric) -> Unit
) : RecyclerView.Adapter<FabricAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivFabric: ImageView = view.findViewById(R.id.ivFabric)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvDetails: TextView = view.findViewById(R.id.tvDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_fabric, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val fabric = fabrics[position]
        holder.tvName.text = fabric.name
        holder.tvDetails.text = "${fabric.type} • $${fabric.price}/m"

        val imageUrl = "https://6r9g8shz-80.inc1.devtunnels.ms/customoutfit/uploads/${fabric.image}"
        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(holder.ivFabric)

        holder.itemView.setOnClickListener { onItemClick(fabric) }
    }

    override fun getItemCount() = fabrics.size

    fun updateData(newList: List<Fabric>) {
        fabrics = newList
        notifyDataSetChanged()
    }
}
