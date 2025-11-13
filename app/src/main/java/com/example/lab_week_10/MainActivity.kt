package com.example.lab_week_10

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.example.lab_week_10.viewmodels.TotalViewModel

class MainActivity : AppCompatActivity() {

    // Buat instance ViewModel (lazy = dibuat hanya saat dibutuhkan)
    private val viewModel by lazy {
        ViewModelProvider(this)[TotalViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup ViewModel & View
        prepareViewModel()
    }

    // Update TextView untuk menampilkan total
    private fun updateText(total: Int) {
        findViewById<TextView>(R.id.text_total).text =
            getString(R.string.text_total, total)
    }

    // Menghubungkan ViewModel ke UI
    private fun prepareViewModel() {

        // Set nilai awal pada UI dari ViewModel
        updateText(viewModel.total)

        // Ketika tombol ditekan → panggil ViewModel untuk increment total
        findViewById<Button>(R.id.button_increment).setOnClickListener {
            val newTotal = viewModel.incrementTotal()
            updateText(newTotal)    // update UI-nya
        }
    }
}
