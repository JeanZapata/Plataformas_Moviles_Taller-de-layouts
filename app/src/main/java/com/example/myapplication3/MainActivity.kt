package com.example.myapplication3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnGoToHome = findViewById<Button>(R.id.btnGoToHome)
        val btnEj1 = findViewById<Button>(R.id.btnEj1)
        val btnEj2 = findViewById<Button>(R.id.btnEj2)
        val btnEj3 = findViewById<Button>(R.id.btnEj3)
        val btnEj4 = findViewById<Button>(R.id.btnEj4)
        val btnEj5 = findViewById<Button>(R.id.btnEj5)
        val btnOption2 = findViewById<Button>(R.id.btnOption2)
        val btnOption3 = findViewById<Button>(R.id.btnOption3)

        // Navegación a la actividad home previa
        btnGoToHome.setOnClickListener {
            startActivity(Intent(this, home::class.java))
        }

        // Navegación a los 5 ejercicios del taller
        btnEj1.setOnClickListener {
            startActivity(Intent(this, Ejercicio1Activity::class.java))
        }

        btnEj2.setOnClickListener {
            startActivity(Intent(this, Ejercicio2Activity::class.java))
        }

        btnEj3.setOnClickListener {
            startActivity(Intent(this, Ejercicio3Activity::class.java))
        }

        btnEj4.setOnClickListener {
            startActivity(Intent(this, Ejercicio4Activity::class.java))
        }

        btnEj5.setOnClickListener {
            startActivity(Intent(this, Ejercicio5Activity::class.java))
        }

        btnOption2.setOnClickListener {
            Toast.makeText(this, "Hiciste clic en el Botón 2", Toast.LENGTH_SHORT).show()
        }

        btnOption3.setOnClickListener {
            Toast.makeText(this, "Hiciste clic en el Botón 3", Toast.LENGTH_SHORT).show()
        }
    }
}