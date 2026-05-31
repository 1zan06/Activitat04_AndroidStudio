package com.example.activitat04_imc

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val imc = intent.getDoubleExtra("imc", 0.0)
        val gender = intent.getStringExtra("gender") ?: ""
        val height = intent.getIntExtra("height", 0)
        val weight = intent.getIntExtra("weight", 0)
        val age = intent.getIntExtra("age", 0)

        val category = when {
            imc < 18.5 -> "Pes baix"
            imc < 25 -> "Pes normal"
            imc < 30 -> "Sobrepès"
            else -> "Obesitat"
        }

        tvResult.text = """
            RESULTAT IMC
            
            IMC: %.2f
            Estat: $category
            
            Sexe: $gender
            Altura: $height cm
            Pes: $weight kg
            Edat: $age anys
        """.trimIndent().format(imc)

        btnBack.setOnClickListener {
            finish()
        }
    }
}