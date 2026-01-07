package com.example.bacanow

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.bacanow.ui.DashboardFragment
import com.example.bacanow.ui.DaftarBukuFragment
import com.example.bacanow.ui.TambahBukuFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Tampilkan Dashboard pertama kali
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, DashboardFragment())
            .commit()

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_dashboard -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, DashboardFragment())
                        .commit()
                    true
                }
                R.id.menu_daftar_buku -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, DaftarBukuFragment())
                        .commit()
                    true
                }
                R.id.menu_tambah_buku -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, TambahBukuFragment())
                        .commit()
                    true
                }
                else -> false
            }
        }
    }
}
