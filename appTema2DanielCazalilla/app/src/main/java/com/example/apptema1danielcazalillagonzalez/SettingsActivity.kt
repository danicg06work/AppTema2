package com.example.apptema1danielcazalillagonzalez

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Context
import android.content.SharedPreferences
import android.widget.Button
import android.widget.EditText
import android.content.Intent
import android.widget.ArrayAdapter
import android.widget.Spinner

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.settings_layout)

        //Telefono y boton de aceptar
        val textoTelefono = findViewById<EditText>(R.id.Phone)
        val botonGuardar = findViewById<Button>(R.id.button)


        val compartido = getSharedPreferences("compartido",MODE_PRIVATE)
        botonGuardar.setOnClickListener {
            var numero = "000000000"
            numero = textoTelefono.text.toString()
            compartido.edit().putString("numero", numero).apply()
            val menu = Intent(this, CargandoActivity::class.java)
            startActivity(menu)
        }

        //Fecha
        val editFecha = findViewById<EditText>(R.id.fecha)

        editFecha.setOnClickListener {
            val calendario = java.util.Calendar.getInstance()
            val año = calendario.get(java.util.Calendar.YEAR)
            val mes = calendario.get(java.util.Calendar.MONTH)
            val dia = calendario.get(java.util.Calendar.DAY_OF_MONTH)

            val datePicker = android.app.DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    val fecha = "$dayOfMonth/${month + 1}/$year"
                    editFecha.setText(fecha)
                },
                año,
                mes,
                dia
            )
            datePicker.show()
        }

        //Spinner
        val spinner = findViewById<Spinner>(R.id.spinnerOpciones)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.opciones_spinner,
            android.R.layout.simple_spinner_item
        )

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }
}