package com.simats.customoutfit

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class BookingAdapter(
    private val bookings: List<Booking>,
    private val onItemClick: (Booking) -> Unit
) : RecyclerView.Adapter<BookingAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvCustomerName)
        val service: TextView = view.findViewById(R.id.tvServiceType)
        val status: TextView = view.findViewById(R.id.tvStatus)
        val date: TextView = view.findViewById(R.id.tvDateTime)
        val amount: TextView = view.findViewById(R.id.tvAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_booking, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val booking = bookings[position]
        holder.name.text = booking.customerName
        holder.service.text = booking.serviceType
        holder.status.text = booking.status
        holder.date.text = booking.date
        holder.amount.text = "$${booking.amount}"

        // Set status colors
        val context = holder.itemView.context
        when (booking.status) {
            "Pending" -> {
                holder.status.setTextColor(ContextCompat.getColor(context, android.R.color.holo_orange_dark))
                holder.status.setBackgroundColor(0xFFFFF3E0.toInt())
            }
            "Confirmed" -> {
                holder.status.setTextColor(0xFF2196F3.toInt())
                holder.status.setBackgroundColor(0xFFE3F2FD.toInt())
            }
            "Completed" -> {
                holder.status.setTextColor(0xFF4CAF50.toInt())
                holder.status.setBackgroundColor(0xFFE8F5E9.toInt())
            }
            "Cancelled" -> {
                holder.status.setTextColor(0xFFF44336.toInt())
                holder.status.setBackgroundColor(0xFFFFEBEE.toInt())
            }
        }

        holder.itemView.setOnClickListener { onItemClick(booking) }
    }

    override fun getItemCount() = bookings.size
}
