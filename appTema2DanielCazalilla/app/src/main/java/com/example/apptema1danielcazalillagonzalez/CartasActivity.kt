package com.example.apptema1danielcazalillagonzalez

import android.animation.ObjectAnimator
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.Button
import kotlin.random.Random

class CartasActivity : AppCompatActivity() {

    private lateinit var imageCarta1: ImageView
    private lateinit var imageCarta2: ImageView
    private lateinit var imageCarta3: ImageView
    private lateinit var txtMensaje: TextView
    private lateinit var buttonRevelar: Button

    private val mensajes = arrayOf(
        "JavaScript es muy inflavalorado",
        "Cuidado con la fecha de entrega",
        "Tiempo de descanso es lo que necesitas",
        "Por que falla AndroidStudio?",
        "Aprobecha para copiar",
        "Depura bien tu codigo",
        "Error 404 se acerca",
        "Juangu esta a la vuelta de la esquina",
        "Santi te dara una alegria hoy . . ."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cartas)

        imageCarta1 = findViewById(R.id.imageCarta1)
        imageCarta2 = findViewById(R.id.imageCarta2)
        imageCarta3 = findViewById(R.id.imageCarta3)
        txtMensaje = findViewById(R.id.txtMensaje)
        buttonRevelar = findViewById(R.id.buttonRevelar)

        buttonRevelar.setOnClickListener {
            revelarCartas()
        }
    }

    private fun revelarCartas() {
        val cartas = arrayOf(
            R.drawable.carta1, R.drawable.carta2, R.drawable.carta3,
            R.drawable.carta4, R.drawable.carta5, R.drawable.carta6,
            R.drawable.carta7, R.drawable.carta8, R.drawable.carta9
        )

        val selectedIndices = Array(3) { Random.nextInt(cartas.size) }
        val imageViews = arrayOf(imageCarta1, imageCarta2, imageCarta3)

        for (i in 0..2) {
            // Animación de flip
            val flip = ObjectAnimator.ofFloat(imageViews[i], "rotationY", 0f, 180f)
            flip.duration = 300
            flip.start()

            imageViews[i].setImageResource(cartas[selectedIndices[i]])
        }

        // Mensaje aleatorio
        txtMensaje.text = mensajes[Random.nextInt(mensajes.size)]
    }
}
