package com.example.bacanow.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bacanow.R
import com.example.bacanow.data.BukuDatabase
import kotlinx.coroutines.launch

class DaftarBukuFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_daftar_buku, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_buku)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val db = BukuDatabase.getDatabase(requireContext())

        // ⬇️ INI BAGIAN PENTING (COROUTINE)
        viewLifecycleOwner.lifecycleScope.launch {
            val bukuList = db.bukuDao().getSemuaBuku()
            recyclerView.adapter = BukuAdapter(bukuList)
        }

        return view
    }
}
