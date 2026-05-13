package com.example.finals.ui.theme

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.finals.R

class RideAdapter(private val rides: List<Map<String, String>>) :
    RecyclerView.Adapter<RideAdapter.RideViewHolder>() {

    class RideViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCarName: TextView = itemView.findViewById(R.id.tvCarName)
        val tvFare: TextView = itemView.findViewById(R.id.tvFare)
        val tvLocation: TextView = itemView.findViewById(R.id.tvLocation)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RideViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_item, parent, false)
        return RideViewHolder(view)
    }

    override fun onBindViewHolder(holder: RideViewHolder, position: Int) {
        val ride = rides[position]

        // Access values from map
        val carName = ride["carName"] ?: "Unknown"
        val fare = ride["fare"] ?: "$0.00"
        val location = ride["location"] ?: "Unknown"

        holder.tvCarName.text = carName
        holder.tvFare.text = "Fare: $fare"
        holder.tvLocation.text = location

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ride::class.java)
            intent.putExtra("carName", carName)
            intent.putExtra("fare", fare)
            intent.putExtra("location", location)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = rides.size
}