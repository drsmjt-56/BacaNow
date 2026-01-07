package com.example.bacanow.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface BukuDao {

    @Insert
    suspend fun tambahBuku(buku: BukuEntity)

    @Query("SELECT * FROM buku")
    suspend fun getSemuaBuku(): List<BukuEntity>
}
