package com.example.ejercicio12

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnLlamar: Button
    private lateinit var btnEnviarCorreo: Button
    private lateinit var btnAbrirMaps: Button
    private lateinit var btnCompartirTexto: Button
    private lateinit var btnAbrirWeb: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnLlamar = findViewById(R.id.btnLlamar)
        btnEnviarCorreo = findViewById(R.id.btnEnviarCorreo)
        btnAbrirMaps = findViewById(R.id.btnAbrirMaps)
        btnCompartirTexto = findViewById(R.id.btnCompartirTexto)
        btnAbrirWeb = findViewById(R.id.btnAbrirWeb)

        btnLlamar.setOnClickListener {
            val numero = "123456789" // Cambia por el número deseado
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$numero")
            }
            startActivity(intent)
        }

        btnEnviarCorreo.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:") // Solo abre apps de correo
                putExtra(Intent.EXTRA_EMAIL, arrayOf("destinatario@ejemplo.com"))
                putExtra(Intent.EXTRA_SUBJECT, "Asunto del correo")
                putExtra(Intent.EXTRA_TEXT, "Cuerpo del mensaje")
            }
            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "No hay aplicaciones de correo", Toast.LENGTH_SHORT).show()
            }
        }

        btnAbrirMaps.setOnClickListener {
            val latitud = 48.8584
            val longitud = 2.2945
            val uri = Uri.parse("geo:$latitud,$longitud?q=$latitud,$longitud(Torre Eiffel)")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }

        btnCompartirTexto.setOnClickListener {
            val textoCompartir = "Hola, este es un texto compartido desde mi app de Android"
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, textoCompartir)
            }
            startActivity(Intent.createChooser(intent, "Compartir vía"))
        }

        btnAbrirWeb.setOnClickListener {
            val url = "https://www.google.com"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}