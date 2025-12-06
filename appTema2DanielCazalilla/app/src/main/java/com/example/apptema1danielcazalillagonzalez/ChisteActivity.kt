package com.example.apptema1danielcazalillagonzalez

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.util.Log
import android.view.View
import com.example.apptema1danielcazalillagonzalez.databinding.ActivityChisteBinding
import java.util.Locale
import kotlin.random.Random

class ChisteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChisteBinding
    private lateinit var textToSpeech: TextToSpeech

    private val TOUCH_MAX_TIME = 500
    private var touchLastTime: Long = 0
    private val MYTAG = "LOGCAT"
    private lateinit var chistes: Array<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChisteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configureTextToSpeech()
        loadChistes()
        initEvent()
    }

    private fun loadChistes() {
        chistes = resources.getStringArray(R.array.chistes)
    }

    private fun configureTextToSpeech() {
        textToSpeech = TextToSpeech(applicationContext) { status ->
            if (status != TextToSpeech.ERROR) {
                textToSpeech.language = Locale.getDefault()
                Log.i(MYTAG, "TextToSpeech configurado correctamente.")
            } else {
                Log.e(MYTAG, "Error en la inicialización del TextToSpeech.")
            }
        }
    }

    private fun initEvent() {
        binding.btnExample.setOnClickListener {
            val currentTime = System.currentTimeMillis()

            if (currentTime - touchLastTime < TOUCH_MAX_TIME) {

                val chisteAleatorio = chistes.random()
                speak(chisteAleatorio)
                Log.i(MYTAG, "Doble pulsación → chiste reproducido: $chisteAleatorio")
            } else {

                speak("Botón para escuchar un chiste")
                Log.i(MYTAG, "Pulsación simple → descripción reproducida.")
            }

            touchLastTime = currentTime
        }
    }

    private fun speak(text: String) {
        textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    override fun onDestroy() {
        if (::textToSpeech.isInitialized) {
            textToSpeech.stop()
            textToSpeech.shutdown()
        }
        super.onDestroy()
    }
}
