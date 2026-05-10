package com.example.juegotrivia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombreJugador)
        val btnEmpezar = findViewById<Button>(R.id.btnEmpezar)
        val btnPuntajes = findViewById<Button>(R.id.btnPuntajes)
        val btnDesarrolladores = findViewById<Button>(R.id.btnDesarrolladores)

        btnEmpezar.setOnClickListener {
            val nombre = etNombre.text.toString()
            if (nombre.isNotEmpty()) {
                val intent = Intent(this, GameActivity::class.java)
                intent.putExtra("JUGADOR", nombre)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor ingresa tu nombre", Toast.LENGTH_SHORT).show()
            }
            etNombre.setText("")

        }

        btnPuntajes.setOnClickListener {
            startActivity(Intent(this, ScoreActivity::class.java))
        }

        btnDesarrolladores.setOnClickListener {
            startActivity(Intent(this, DevActivity::class.java))
        }
    }
}