package com.girhan.projectto

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.ArrayList

class MainActivity : AppCompatActivity() {

    lateinit var btnInput: Button
    lateinit var EtNama: EditText
    lateinit var EtDurasi: EditText
    lateinit var EtPrioritas: EditText
    lateinit var rvPekerjaan: RecyclerView
    lateinit var adapter: PekerjaanAdapter
    val kerjaan = ArrayList<SimpanKerjaan>()

    lateinit var btnOptimasi: Button
    lateinit var BtnRiwayat: Button
    var judulAktif = ""



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnInput = findViewById(R.id.btnInput)

        rvPekerjaan = findViewById(R.id.rvPekerjaan)
        btnOptimasi = findViewById(R.id.btnOptimasi)
        adapter = PekerjaanAdapter(kerjaan)
        BtnRiwayat = findViewById(R.id.btnRiwayat)

        rvPekerjaan.layoutManager = LinearLayoutManager(this)
        rvPekerjaan.adapter = adapter


        btnInput.setOnClickListener {
            InputDialog();
        }
        btnOptimasi.setOnClickListener {
            ProsesOptimasi()
        }

        BtnRiwayat.setOnClickListener {
            startActivity(Intent(this, RiwayatActivity::class.java))
        }


    }

    fun InputDialog(){
        val dialogView = layoutInflater.inflate(R.layout.input_kerja, null)

        val etJudul = dialogView.findViewById<EditText>(R.id.etJudul)
        EtNama = dialogView.findViewById(R.id.etNama)
        EtDurasi = dialogView.findViewById(R.id.etDurasi)
        EtPrioritas = dialogView.findViewById(R.id.etPrioritas)

        AlertDialog.Builder(this)
            .setTitle("Masukan Inputan")
            .setView(dialogView)
            .setPositiveButton("Simpan"){_, _ ->

                judulAktif = etJudul.text.toString()   // ← SIMPAN JUDUL

                val nama = EtNama.text.toString()
                val durasi = EtDurasi.text.toString().toInt()
                val prioritas = EtPrioritas.text.toString().toInt()

                kerjaan.add(SimpanKerjaan(nama, durasi, prioritas))
                adapter.notifyDataSetChanged()
            }
            .setNegativeButton("Batal", null)
            .show()
    }


    fun ProsesOptimasi(){

        if (judulAktif.isEmpty()) {
            AlertDialog.Builder(this)
                .setMessage("Judul belum diisi")
                .setPositiveButton("OK", null)
                .show()
            return
        }

        val batasWaktu = 210
        var waktuTerpakai = 0
        var totalPrioritas = 0

        val sortedList = kerjaan.sortedByDescending {
            it.prioritas.toDouble() / it.durasi.toDouble()
        }

        val hasil = ArrayList<SimpanKerjaan>()

        for (p in sortedList) {
            if (waktuTerpakai + p.durasi <= batasWaktu) {
                hasil.add(p)
                waktuTerpakai += p.durasi
                totalPrioritas += p.prioritas
            }
        }

        val riwayat = RiwayatOptimasi(
            judulAktif,
            hasil,
            waktuTerpakai,
            totalPrioritas
        )

        RiwayatStore.daftarRiwayat.add(riwayat)

        kerjaan.clear()
        adapter.notifyDataSetChanged()
        judulAktif = ""

    }


    fun tampilkanHasil(
        hasil: ArrayList<SimpanKerjaan>,
        waktu: Int,
        prioritas: Int
    ) {
        val builder = StringBuilder()

        for (p in hasil) {
            builder.append("- ${p.nama} (${p.durasi} menit, P${p.prioritas})\n")
        }

        builder.append("\nTotal waktu: $waktu menit")
        builder.append("\nTotal prioritas: $prioritas")

        AlertDialog.Builder(this)
            .setTitle("Hasil Optimasi")
            .setMessage(builder.toString())
            .setPositiveButton("OK", null)
            .show()
    }




}