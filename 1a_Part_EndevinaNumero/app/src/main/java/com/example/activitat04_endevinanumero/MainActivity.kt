package com.example.activitat04_endevinanumero

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var tvDate: TextView
    private lateinit var btnStart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUsername = findViewById(R.id.etUsername)
        tvDate = findViewById(R.id.tvDate)
        btnStart = findViewById(R.id.btnStart)

        val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        tvDate.text = "Data actual: $currentDate"

        btnStart.setOnClickListener {
            val username = etUsername.text.toString().trim()

            if (username.isNotEmpty()) {
                val intent = Intent(this, StartActivity::class.java)
                intent.putExtra("username", username)
                startActivity(intent)
            } else {
                etUsername.error = "Introdueix el teu nom"
            }
        }
    }
}