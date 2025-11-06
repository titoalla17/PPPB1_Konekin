package com.example.konekin

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.konekin.databinding.ActivityMainBinding
import com.example.konekin.model.Users
import com.example.konekin.network.ApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // Membuat instance dari ApiClient untuk melakukan request ke server
        val client = ApiClient.getInstance()

        // Memanggil endpoint API untuk mendapatkan semua data user
        val response = client.getAllUsers()

        // Menyiapkan list kosong untuk menampung nama-nama user dari hasil API
        val userList = ArrayList<String>()

        // Menjalankan request API secara asynchronous menggunakan Retrofit
        response.enqueue(object : Callback<Users> {
            // Fungsi ini akan dijalankan jika server merespons dengan sukses (HTTP 200)
            override fun onResponse(call: Call<Users>, response: Response<Users>) {
                // Fungsi ini akan dijalankan jika server merespons dengan sukses (HTTP 200)
                for (i in response.body()!!.data) {
                    // Menambahkan nama karyawan ke list
                    userList.add(i.employeeName)
                }

                // Membuat adapter untuk menampilkan daftar nama dalam ListView
                val listAdapter = ArrayAdapter(
                    this@MainActivity,
                    android.R.layout.simple_list_item_1,
                    userList
                )

                // Menghubungkan adapter ke ListView di layout (lvNama)
                binding.lvNama.adapter = listAdapter
            }

            // Fungsi ini dijalankan jika request ke server gagal
            override fun onFailure(call: Call<Users>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Koneksi error",
                    Toast.LENGTH_LONG).show()
            }
        })
    }
}