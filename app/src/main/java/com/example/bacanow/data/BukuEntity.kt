package com.example.bacanow.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "buku")
data class BukuEntity(
    @PrimaryKey(autoGenerate = true)
    val id_buku: Int = 0,
    val judul: String,
    val penulis: String,
    val genre: String
)
