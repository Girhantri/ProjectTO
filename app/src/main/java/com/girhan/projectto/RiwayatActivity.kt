package com.girhan.projectto

import android.app.AlertDialog
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.ArrayList


class RiwayatActivity : AppCompatActivity() {

    lateinit var rvRiwayat: RecyclerView
    lateinit var adapter: RiwayatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat)

        rvRiwayat = findViewById(R.id.rvRiwayat)

        adapter = RiwayatAdapter(RiwayatStore.daftarRiwayat) { riwayat ->
            tampilkanDetail(riwayat)
        }

        rvRiwayat.layoutManager = LinearLayoutManager(this)
        rvRiwayat.adapter = adapter

    }

    fun tampilkanDetail(riwayat: RiwayatOptimasi) {
        val builder = StringBuilder()

        for (p in riwayat.hasil) {
            builder.append("- ${p.nama} (${p.durasi} menit, P${p.prioritas})\n")
        }

        builder.append("\nTotal waktu: ${riwayat.totalWaktu} menit")
        builder.append("\nTotal prioritas: ${riwayat.totalPrioritas}")

        AlertDialog.Builder(this)
            .setTitle(riwayat.judul)
            .setMessage(builder.toString())
            .setPositiveButton("OK", null)
            .show()
    }

}
