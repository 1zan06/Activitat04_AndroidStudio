package com.example.activitat04_endevinanumero

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class StartActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var btnOne: Button
    private lateinit var btnTwo: Button
    private lateinit var btnThree: Button
    private lateinit var btnBack: Button

    private var secretNumber = 1
    private var username = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start)

        tvWelcome = findViewById(R.id.tvWelcome)
        btnOne = findViewById(R.id.btnOne)
        btnTwo = findViewById(R.id.btnTwo)
        btnThree = findViewById(R.id.btnThree)
        btnBack = findViewById(R.id.btnBack)

        username = intent.getStringExtra("username") ?: "Usuari"
        secretNumber = Random.nextInt(1, 4)

        tvWelcome.text = "Hola, $username! Endevina un número del 1 al 3"

        btnOne.setOnClickListener { checkNumber(1) }
        btnTwo.setOnClickListener { checkNumber(2) }
        btnThree.setOnClickListener { checkNumber(3) }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun checkNumber(selectedNumber: Int) {
        val intent = if (selectedNumber == secretNumber) {
            Intent(this, SuccessActivity::class.java)
        } else {
            Intent(this, ErrorActivity::class.java)
        }

        intent.putExtra("username", username)
        intent.putExtra("selectedNumber", selectedNumber)
        intent.putExtra("secretNumber", secretNumber)
        startActivity(intent)
    }
}