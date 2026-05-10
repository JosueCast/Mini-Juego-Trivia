package com.example.juegotrivia

import android.content.Context
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    private lateinit var tvPregunta: TextView
    private lateinit var tvPuntajeActual: TextView
    private lateinit var rgOpciones: RadioGroup
    private lateinit var rbOp1: RadioButton
    private lateinit var rbOp2: RadioButton
    private lateinit var rbOp3: RadioButton
    private lateinit var btnSiguiente: Button

    private var jugador = ""
    private var puntaje = 0
    private var preguntaActual = 0

    // 10 Preguntas de Cultura General Gamer
    private val preguntas = arrayOf(
        "¿De qué color es la gorra de Luigi, el hermano de Mario Bros?",
        "¿Qué debe comer Pac-Man para poder comerse a los fantasmas?",
        "En Minecraft, ¿cuál es el mineral clásico más icónico y valioso para armaduras?",
        "¿De qué país es originario el mundialmente famoso juego Tetris?",
        "¿Qué significan las siglas GTA en la exitosa saga de Rockstar Games?",
        "¿Qué animal es Sonic, la velocísima mascota de la compañía SEGA?",
        "¿Cuál es el Pokémon número 001 en la Pokédex original?",
        "En Fortnite, ¿desde qué vehículo saltan los jugadores a la isla?",
        "¿De qué país es originario el luchador Ryu en la saga Street Fighter?",
        "¿En qué evento histórico está ambientado el primer Call of Duty?"
    )

    private val opciones = arrayOf(
        arrayOf("Azul", "Roja", "Verde"),
        arrayOf("Bolas de energía", "Frutas", "Monedas"),
        arrayOf("Oro", "Diamante", "Esmeralda"),
        arrayOf("Japón", "Estados Unidos", "Rusia (Unión Soviética)"),
        arrayOf("Global Tactical Assault", "Grand Theft Auto", "Great Time Action"),
        arrayOf("Un zorro", "Un gato", "Un erizo"),
        arrayOf("Pikachu", "Bulbasaur", "Charmander"),
        arrayOf("Autobús de Batalla", "Helicóptero de Combate", "Avión de Suministros"),
        arrayOf("China", "Corea del Sur", "Japón"),
        arrayOf("Guerra de Vietnam", "Segunda Guerra Mundial", "Guerra Fría")
    )

    // El número indica cuál opción es la correcta (0 para la primera, 1 para la segunda, 2 para la tercera)
    private val respuestasCorrectas = intArrayOf(2, 0, 1, 2, 1, 2, 1, 0, 2, 1)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        jugador = intent.getStringExtra("JUGADOR") ?: "Gamer"
        findViewById<TextView>(R.id.tvJugador).text = "🎮 $jugador"

        tvPuntajeActual = findViewById(R.id.tvPuntajeActual)
        tvPregunta = findViewById(R.id.tvPregunta)
        rgOpciones = findViewById(R.id.rgOpciones)
        rbOp1 = findViewById(R.id.rbOp1)
        rbOp2 = findViewById(R.id.rbOp2)
        rbOp3 = findViewById(R.id.rbOp3)
        btnSiguiente = findViewById(R.id.btnSiguiente)

        cargarPregunta()

        btnSiguiente.setOnClickListener {
            val seleccion = rgOpciones.indexOfChild(findViewById(rgOpciones.checkedRadioButtonId))
            if (seleccion == -1) {
                Toast.makeText(this, "Selecciona una respuesta primero", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // FEEDBACK INMEDIATO
            if (seleccion == respuestasCorrectas[preguntaActual]) {
                puntaje += 10
                tvPuntajeActual.text = "Puntos: $puntaje"
                Toast.makeText(this, "¡Correcto! +10 pts", Toast.LENGTH_SHORT).show()
            } else {
                val correcta = opciones[preguntaActual][respuestasCorrectas[preguntaActual]]
                Toast.makeText(this, "Fallaste. Era: $correcta", Toast.LENGTH_LONG).show()
            }

            preguntaActual++
            if (preguntaActual < preguntas.size) {
                cargarPregunta()
            } else {
                guardarPuntaje()
                // El mensaje de fin ahora es dinámico y calcula basado en el total de preguntas
                Toast.makeText(this, "🏆 Fin. Aciertos: ${puntaje/10}/${preguntas.size}", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }

    private fun cargarPregunta() {
        rgOpciones.clearCheck()
        tvPregunta.text = preguntas[preguntaActual]
        rbOp1.text = opciones[preguntaActual][0]
        rbOp2.text = opciones[preguntaActual][1]
        rbOp3.text = opciones[preguntaActual][2]

        if(preguntaActual == preguntas.size - 1) {
            btnSiguiente.text = "Finalizar Trivia"
        } else {
            btnSiguiente.text = "Siguiente"
        }
    }

    private fun guardarPuntaje() {
        val prefs = getSharedPreferences("TriviaScores", Context.MODE_PRIVATE)
        val historialAnterior = prefs.getString("historial", "") ?: ""
        val nuevoHistorial = if (historialAnterior.isEmpty()) "$jugador:$puntaje" else "$historialAnterior|$jugador:$puntaje"
        prefs.edit().putString("historial", nuevoHistorial).apply()
    }
}