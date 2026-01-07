package com.example.bacanow.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bacanow.R
import com.example.bacanow.data.BukuEntity

class BukuAdapter(private val listBuku: List<BukuEntity>) :
    RecyclerView.Adapter<BukuAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvJudul: TextView = view.findViewById(R.id.txt_judul)
        val tvPenulis: TextView = view.findViewById(R.id.txt_penulis)
        val tvGenre: TextView = view.findViewById(R.id.txt_genre)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_buku, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = listBuku.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val buku = listBuku[position]
        holder.tvJudul.text = buku.judul
        holder.tvPenulis.text = buku.penulis
        holder.tvGenre.text = buku.genre
    }
}
