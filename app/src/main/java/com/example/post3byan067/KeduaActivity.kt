package com.example.post3byan067

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.post3byan067.databinding.ActivityKeduaBinding

class KeduaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityKeduaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKeduaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        val fullname = intent.getStringExtra("EXTRA_FULLNAME")
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val age = intent.getStringExtra("EXTRA_AGE")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val gender = intent.getStringExtra("EXTRA_GENDER")

        binding.apply{
            hasilfullname.text = fullname
            hasilusername.text = username
            hasilumur.text = age
            hasilemail.text = email
            hasilgender.text = gender
        }

        binding.btnkembali.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

    }
}