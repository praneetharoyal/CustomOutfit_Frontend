package com.simats.customoutfit

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class RecentActivityAdapter(
    private val list: List<RecentActivityItem>
) : RecyclerView.Adapter<RecentActivityAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.activityTitle)
        val desc: TextView = itemView.findViewById(R.id.activityDesc)
        val btnAccept: Button = itemView.findViewById(R.id.btnAccept)
        val btnReject: Button = itemView.findViewById(R.id.btnReject)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_activity, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.title.text = item.title
        holder.desc.text = item.description

        holder.btnAccept.setOnClickListener {
            Toast.makeText(holder.itemView.context, "${item.title} Accepted as Pending", Toast.LENGTH_SHORT).show()
            // Logic to move to Pending in Bookings would go here
        }

        holder.btnReject.setOnClickListener {
            Toast.makeText(holder.itemView.context, "${item.title} Rejected (Cancelled)", Toast.LENGTH_SHORT).show()
            // Logic to move to Cancelled in Bookings would go here
        }
    }

    override fun getItemCount(): Int = list.size
}
