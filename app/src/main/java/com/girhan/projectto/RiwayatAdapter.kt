package com.girhan.projectto

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class RiwayatAdapter(
    private val data: ArrayList<RiwayatOptimasi>,
    private val onItemClick: (RiwayatOptimasi) -> Unit
) : RecyclerView.Adapter<RiwayatAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvJudul: TextView = view.findViewById(R.id.tvJudul)
        val tvRingkasan: TextView = view.findViewById(R.id.tvRingkasan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_riwayat, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val r = data[position]

        holder.tvJudul.text = r.judul
        holder.tvRingkasan.text =
            "Waktu: ${r.totalWaktu} menit | Prioritas: ${r.totalPrioritas}"

        holder.itemView.setOnClickListener {
            onItemClick(r)
        }
    }


    override fun getItemCount() = data.size
}

