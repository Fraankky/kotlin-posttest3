package com.example.posttest3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import com.example.posttest3.databinding.ActivityResultBinding



class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    companion object {
        const val DATA_NAMA = "extra_nama"
        const val DATA_NAMA_LENGKAP = "extra_nama_lengkap"
        const val DATA_EMAIL = "extra_email"
        const val DATA_UMUR = "extra_umur"
        const val DATA_GENDER = "extra_gender"
        const val DATA_PASSWORD = "extra_password"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        binding.etPasswordResult.transformationMethod =
            android.text.method.PasswordTransformationMethod.getInstance()
        setContentView(binding.root)

        // Get data from intent
        val nama = intent.getStringExtra(DATA_NAMA)
        val namaLengkap = intent.getStringExtra(DATA_NAMA_LENGKAP)
        val email = intent.getStringExtra(DATA_EMAIL)
        val umur = intent.getStringExtra(DATA_UMUR)
        val gender = intent.getStringExtra(DATA_GENDER)
        val password = intent.getStringExtra(DATA_PASSWORD)

        // Display data in EditText fields
        binding.apply {
            etNamaResult.setText(nama)
            etNamaLengkapResult.setText(namaLengkap)
            etEmailResult.setText(email)
            etUmurResult.setText(umur)
            etGenderResult.setText(gender)
            etPasswordResult.transformationMethod =
                PasswordTransformationMethod.getInstance()
        }
    }
}