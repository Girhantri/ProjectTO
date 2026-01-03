package com.girhan.projectto

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PekerjaanAdapter(
    private val list: ArrayList<SimpanKerjaan>
) : RecyclerView.Adapter<PekerjaanAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvDurasi: TextView = itemView.findViewById(R.id.tvDurasi)
        val tvPrioritas: TextView = itemView.findViewById(R.id.tvPrioritas)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pekerjaan, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pekerjaan = list[position]

        holder.tvNama.text = pekerjaan.nama
        holder.tvDurasi.text = "Durasi: ${pekerjaan.durasi} menit"
        holder.tvPrioritas.text = "Prioritas: ${pekerjaan.prioritas}"
    }

    override fun getItemCount(): Int {
        return list.size
    }
}
