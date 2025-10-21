package com.example.posttest3

import android.content.Intent
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.RadioButton

import com.example.posttest3.databinding.ActivityMainBinding



class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnLogin.setOnClickListener {
                val nama = etNama.text.toString()
                val namaLengkap = etNamaLengkap.text.toString()
                val email = etEmail.text.toString()
                val umur = etUmur.text.toString()
                val selectedGenderId = rgGender.checkedRadioButtonId
                val gender = if (selectedGenderId != -1) {
                    findViewById<RadioButton>(selectedGenderId).text.toString()
                } else {
                    ""
                }
                val password = etPassword.text.toString()


                if (nama.isEmpty() || namaLengkap.isEmpty() || email.isEmpty() ||
                    umur.isEmpty() || gender.isEmpty() || password.isEmpty()) {
                    tvFeedback.text = "Mohon lengkapi semua data!"
                    tvFeedback.setTextColor(Color.RED)
                    tvFeedback.visibility = View.VISIBLE
                    return@setOnClickListener
                }

                // Show feedback message
                tvFeedback.text = "LOGIN BERHASIL BRAYYYY"
                tvFeedback.visibility = View.VISIBLE


                // Navigate to ResultActivity after a short delay
                tvFeedback.postDelayed({
                    val intent = Intent(this@MainActivity, ResultActivity::class.java).apply {
                        putExtra(ResultActivity.DATA_NAMA, nama)
                        putExtra(ResultActivity.DATA_NAMA_LENGKAP, namaLengkap)
                        putExtra(ResultActivity.DATA_EMAIL, email)
                        putExtra(ResultActivity.DATA_UMUR, umur)
                        putExtra(ResultActivity.DATA_GENDER, gender)
                        putExtra(ResultActivity.DATA_PASSWORD, password)
                    }
                    startActivity(intent)

                    tvFeedback.visibility = View.GONE
                }, 1000) // 1 second delay
            }
        }
    }
}