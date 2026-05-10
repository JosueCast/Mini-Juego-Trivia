package com.example.juegotrivia

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val tvLista = findViewById<TextView>(R.id.tvListaPuntajes)
        val prefs = getSharedPreferences("TriviaScores", Context.MODE_PRIVATE)
        val historial = prefs.getString("historial", "") ?: ""

        if (historial.isEmpty()) {
            tvLista.text = "Aún no hay partidas jugadas."
            return
        }

        // Convertir el texto guardado en una lista ordenada
        val listaJugadores = historial.split("|").mapNotNull {
            val partes = it.split(":")
            if (partes.size == 2) Pair(partes[0], partes[1].toIntOrNull() ?: 0) else null
        }

        // Ordenar de mayor a menor y tomar los primeros 5
        val top5 = listaJugadores.sortedByDescending { it.second }.take(5)

        var textoTop5 = ""
        top5.forEachIndexed { index, jugador ->
            textoTop5 += "${index + 1}. ${jugador.first} - ${jugador.second} pts\n"
        }

        tvLista.text = textoTop5
        findViewById<Button>(R.id.btnVolverScore).setOnClickListener {
            finish()
        }
    }
}