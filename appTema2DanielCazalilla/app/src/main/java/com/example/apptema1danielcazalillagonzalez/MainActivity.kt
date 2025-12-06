package com.example.apptema1danielcazalillagonzalez

import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import android.provider.AlarmClock
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.Manifest
import android.provider.Settings
import android.widget.Toast

import java.util.Calendar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val compartido = getSharedPreferences("compartido", MODE_PRIVATE)
        val numero = compartido.getString("numero", "")
        //Mostrar numero
        val showNumero = findViewById<TextView>(R.id.mostrarnumero)
        showNumero.text = "( " + numero + " )"
        //Llamar
        //Hago una funcion para no bloquear el resto de botones
        fun hacerLLamada(numero :String?){

        }
        val btnLlamar = findViewById<ImageButton>(R.id.llamar)
        btnLlamar.setOnClickListener {
            if (!numero.isNullOrEmpty()) {
                when {
                    // SI ya tiene permiso:
                    ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.CALL_PHONE
                    ) == PackageManager.PERMISSION_GRANTED -> {
                        val intent = Intent(Intent.ACTION_CALL)
                        intent.data = Uri.parse("tel:$numero")
                        startActivity(intent)
                    }

                    // Pido el permiso:
                    ActivityCompat.shouldShowRequestPermissionRationale(
                        this,
                        Manifest.permission.CALL_PHONE
                    ) -> {
                        ActivityCompat.requestPermissions(
                            this,
                            arrayOf(Manifest.permission.CALL_PHONE),
                            1
                        )
                    }

                    // Si el usuario es tonto y ha dicho que no:
                    else -> {
                        Toast.makeText(
                            this,
                            "Debes habilitar el permiso desde ajustes",
                            Toast.LENGTH_LONG
                        ).show()
                        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                        intent.data = Uri.parse("package:$packageName")
                        startActivity(intent)
                    }
                }
            }
        }
                //Abrir enlace
                val btnEnlace = findViewById<ImageButton>(R.id.web)
                btnEnlace.setOnClickListener {

                    val url = "https://cars.mclaren.com/es-es"
                    val entrarUrl = Intent(Intent.ACTION_VIEW)
                    entrarUrl.data = Uri.parse(url)
                    startActivity(entrarUrl)
                }

                //Abir maps
                val btnMapa = findViewById<ImageButton>(R.id.gps)
                btnMapa.setOnClickListener {
                    val direccion =
                        "Carrer de la Botànica, 81, 08908 L'Hospitalet de Llobregat, Barcelona"
                    val abrirGps = Intent(Intent.ACTION_VIEW)
                    abrirGps.data = Uri.parse("geo:0,0?q=${Uri.encode(direccion)}")
                    startActivity(abrirGps)
                }

                //Alarma
                val btnAlarma = findViewById<ImageButton>(R.id.alarma)
                btnAlarma.setOnClickListener {
                    //Esto es para luego meterlo en la alarma , coge el tiempo actual y le suma 2 minutos
                    val calendario = Calendar.getInstance()
                    calendario.add(Calendar.MINUTE, 2)
                    val hora = calendario.get(Calendar.HOUR_OF_DAY)
                    val minuto = calendario.get(Calendar.MINUTE)

                    // Esto poner la alarma en si
                    val ponerAlarma = Intent(AlarmClock.ACTION_SET_ALARM).apply {
                        putExtra(AlarmClock.EXTRA_HOUR, hora)
                        putExtra(AlarmClock.EXTRA_MINUTES, minuto)
                        putExtra(
                            AlarmClock.EXTRA_MESSAGE,
                            "Alarma programada para dentro de 2 minutos"
                        )

                    }

                    // Se incia la alarma
                    startActivity(ponerAlarma)

                }

                //Configuración
                val btnCOnfiguracion = findViewById<ImageButton>(R.id.configuracion)
                btnCOnfiguracion.setOnClickListener {
                    val abrirCOnfiguracion = Intent(this, SettingsActivity::class.java)
                    startActivity(abrirCOnfiguracion);
                }

                //Chiste
            val btnChiste = findViewById<ImageButton>(R.id.chiste)
            btnChiste.setOnClickListener{
                val abrirChiste = Intent(this, ChisteActivity::class.java)
                startActivity(abrirChiste);
            }

        //Dados
        val btnDados = findViewById<ImageButton>(R.id.dado)
        btnDados.setOnClickListener{
            val abrirDados = Intent(this, CartasActivity::class.java)
            startActivity(abrirDados);
        }


    }
}