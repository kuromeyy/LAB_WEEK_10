package com.example.lab_week_10.viewmodels

import androidx.lifecycle.ViewModel

// ViewModel menyimpan data "total"
// Tujuannya adalah agar data tetap hidup meskipun Activity dirotasi
class TotalViewModel : ViewModel() {

    // Variabel yang akan tetap bertahan selama ViewModel hidup
    var total: Int = 0

    // Function untuk menambah nilai total lalu mengembalikan nilai barunya
    fun incrementTotal(): Int {
        total++
        return total
    }
}
