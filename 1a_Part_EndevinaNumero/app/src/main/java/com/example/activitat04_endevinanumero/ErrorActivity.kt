package com.example.activitat04_endevinanumero

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ErrorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_error)

        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val username = intent.getStringExtra("username") ?: "Usuari"
        val selectedNumber = intent.getIntExtra("selectedNumber", 0)
        val secretNumber = intent.getIntExtra("secretNumber", 0)

        tvResult.text = """
            Error, $username!
            
            Número triat: $selectedNumber
            Número correcte: $secretNumber
        """.trimIndent()

        btnBack.setOnClickListener {
            finish()
        }
    }
}