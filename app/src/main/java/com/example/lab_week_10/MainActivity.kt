package com.example.lab_week_10

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.lab_week_10.database.Total
import com.example.lab_week_10.database.TotalDatabase
import com.example.lab_week_10.viewmodels.TotalViewModel

class MainActivity : AppCompatActivity() {

    // Database Room instance (dibuat saat pertama kali dipakai)
    private val db by lazy { prepareDatabase() }

    // ViewModel instance (dibuat saat pertama kali dipakai)
    private val viewModel by lazy {
        ViewModelProvider(this)[TotalViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Load nilai awal dari database
        initializeValueFromDatabase()

        // Setup LiveData observer dan button increment
        prepareViewModel()
    }

    // Update UI untuk menampilkan total
    private fun updateText(total: Int) {
        findViewById<TextView>(R.id.text_total).text =
            getString(R.string.text_total, total)
    }

    // Observe LiveData + button click
    private fun prepareViewModel() {
        // Observe LiveData dari ViewModel
        viewModel.total.observe(this) { totalValue ->
            updateText(totalValue)
        }

        // Tombol +1
        findViewById<Button>(R.id.button_increment).setOnClickListener {
            viewModel.incrementTotal()
        }
    }

    // Build Room database
    private fun prepareDatabase(): TotalDatabase {
        return Room.databaseBuilder(
            applicationContext,
            TotalDatabase::class.java,
            "total-database"
        )
            .allowMainThreadQueries() // dipakai sesuai modul
            .build()
    }

    // Load nilai pertama kali dari database
    private fun initializeValueFromDatabase() {
        val result = db.totalDao().getTotal(ID)

        if (result.isEmpty()) {
            // Jika belum ada, buat row baru total = 0
            db.totalDao().insert(Total(id = 1, total = 0))
        } else {
            // Jika ada, load nilai ke ViewModel
            viewModel.setTotal(result.first().total)
        }
    }

    // Save ke database setiap Activity pause
    override fun onPause() {
        super.onPause()

        db.totalDao().update(
            Total(
                ID,
                viewModel.total.value!!
            )
        )
    }

    companion object {
        const val ID: Long = 1 // hanya 1 row total
    }
}
