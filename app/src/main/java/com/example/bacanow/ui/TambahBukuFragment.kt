package com.example.bacanow.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.bacanow.R
import com.example.bacanow.data.BukuDatabase
import com.example.bacanow.data.BukuEntity
import kotlinx.coroutines.launch

class TambahBukuFragment : Fragment(R.layout.fragment_tambah_buku) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val edtJudul = view.findViewById<EditText>(R.id.etJudul)
        val edtPenulis = view.findViewById<EditText>(R.id.etPenulis)
        val edtGenre = view.findViewById<EditText>(R.id.etGenre)
        val btnSimpan = view.findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {

            val judul = edtJudul.text.toString()
            val penulis = edtPenulis.text.toString()
            val genre = edtGenre.text.toString()

            if (judul.isEmpty() || penulis.isEmpty() || genre.isEmpty()) {
                Toast.makeText(requireContext(), "Semua field harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val buku = BukuEntity(
                judul = judul,
                penulis = penulis,
                genre = genre
            )

            lifecycleScope.launch {
                BukuDatabase.getDatabase(requireContext())
                    .bukuDao()
                    .tambahBuku(buku)

                Toast.makeText(requireContext(), "Buku berhasil disimpan", Toast.LENGTH_SHORT).show()

                edtJudul.text.clear()
                edtPenulis.text.clear()
                edtGenre.text.clear()
            }
        }
    }
}
