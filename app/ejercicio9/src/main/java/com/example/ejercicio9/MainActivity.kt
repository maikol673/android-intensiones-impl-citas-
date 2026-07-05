package com.example.ejercicio9

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etTextoCompartir: EditText
    private lateinit var btnCompartir: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTextoCompartir = findViewById(R.id.etTextoCompartir)
        btnCompartir = findViewById(R.id.btnCompartir)

        etTextoCompartir.setText("Hola, este es un texto de prueba que estoy compartiendo desde mi app de Android.")

        btnCompartir.setOnClickListener {
            compartirTexto()
        }
    }
    private fun compartirTexto() {
        val texto = etTextoCompartir.text.toString().trim()

        if (texto.isEmpty()) {
            etTextoCompartir.error = "Escribe algo para compartir"
            return
        }

        val intent = Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, texto)
            putExtra(Intent.EXTRA_SUBJECT, "Compartido desde mi App")
        }

        val chooser = Intent.createChooser(intent, "Compartir vía")
        if (intent.resolveActivity(packageManager) != null) {
            startActivity(chooser)
        } else {
            Toast.makeText(this, "No hay aplicaciones disponibles para compartir", Toast.LENGTH_SHORT).show()
        }
    }
}