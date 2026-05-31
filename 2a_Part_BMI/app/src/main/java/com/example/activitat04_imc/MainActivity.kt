package com.example.activitat04_imc

import android.content.Intent
import android.media.Image
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var height = 170
    private var weight = 70
    private var age = 25
    private var gender = "Home"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMale = findViewById<ImageView>(R.id.imgMale)
        val btnFemale = findViewById<ImageView>(R.id.imgFemale)
        val tvHeight = findViewById<TextView>(R.id.tvHeight)
        val seekHeight = findViewById<SeekBar>(R.id.seekHeight)
        val tvWeight = findViewById<TextView>(R.id.tvWeight)
        val tvAge = findViewById<TextView>(R.id.tvAge)
        val btnWeightMinus = findViewById<Button>(R.id.btnWeightMinus)
        val btnWeightPlus = findViewById<Button>(R.id.btnWeightPlus)
        val btnAgeMinus = findViewById<Button>(R.id.btnAgeMinus)
        val btnAgePlus = findViewById<Button>(R.id.btnAgePlus)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)

        tvHeight.text = "$height cm"
        tvWeight.text = weight.toString()
        tvAge.text = age.toString()
        seekHeight.progress = height

        btnMale.alpha = 1f
        btnFemale.alpha = 0.2f

        btnMale.setOnClickListener {
            gender = "Home"

            btnMale.alpha = 1f
            btnFemale.alpha = 0.2f
        }
        btnFemale.setOnClickListener {
            gender = "Dona"

            btnMale.alpha = 0.2f
            btnFemale.alpha = 1f
        }

        seekHeight.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                height = progress
                tvHeight.text = "$height cm"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnWeightMinus.setOnClickListener {
            if (weight > 1) weight--
            tvWeight.text = weight.toString()
        }

        btnWeightPlus.setOnClickListener {
            weight++
            tvWeight.text = weight.toString()
        }

        btnAgeMinus.setOnClickListener {
            if (age > 1) age--
            tvAge.text = age.toString()
        }

        btnAgePlus.setOnClickListener {
            age++
            tvAge.text = age.toString()
        }

        btnCalculate.setOnClickListener {
            val heightMeters = height / 100.0
            val imc = weight / (heightMeters * heightMeters)

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("imc", imc)
            intent.putExtra("gender", gender)
            intent.putExtra("height", height)
            intent.putExtra("weight", weight)
            intent.putExtra("age", age)
            startActivity(intent)
        }
    }
}