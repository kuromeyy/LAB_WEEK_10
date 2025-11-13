package com.example.lab_week_10.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// Entity = representasi tabel SQLite
@Entity(tableName = "total")
data class Total(

    // Primary Key dengan autoGenerate
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    // Kolom untuk menyimpan total
    @ColumnInfo(name = "total")
    val total: Int = 0
)
