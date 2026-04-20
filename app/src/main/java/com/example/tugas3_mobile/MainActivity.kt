package com.example.tugas3mobile

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tilNama = findViewById<TextInputLayout>(R.id.tilNama)
        val etNama = findViewById<EditText>(R.id.etNama)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val btnTampil = findViewById<Button>(R.id.btnTampil)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnTampil.setOnClickListener {

            val nama = etNama.text.toString().trim()

            if (nama.isEmpty()) {
                tilNama.error = "Nama tidak boleh kosong"
                tvHasil.text = "Nama tidak boleh kosong"
                return@setOnClickListener
            } else {
                tilNama.error = null
            }

            val selectedId = rgGender.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender = findViewById<RadioButton>(selectedId).text.toString()

            var hobi = ""
            if (cbMembaca.isChecked) hobi += "Membaca, "
            if (cbCoding.isChecked) hobi += "Coding, "
            if (cbOlahraga.isChecked) hobi += "Olahraga, "

            if (hobi.isNotEmpty()) {
                hobi = hobi.substring(0, hobi.length - 2)
            } else {
                hobi = "Tidak ada"
            }

            tvHasil.text = "Nama    : $nama\n" +
                    "Kelamin : $gender\n" +
                    "Hobi    : $hobi"
        }
    }
}