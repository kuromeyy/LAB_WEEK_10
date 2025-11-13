package com.example.lab_week_10.database

import androidx.room.*

@Dao
interface TotalDao {

    // Create (INSERT)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(total: Total)

    // Update
    @Update
    fun update(total: Total)

    // Delete
    @Delete
    fun delete(total: Total)

    // Read (SELECT)
    @Query("SELECT * FROM total WHERE id = :id")
    fun getTotal(id: Long): List<Total>

}
