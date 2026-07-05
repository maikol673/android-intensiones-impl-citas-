package com.example.ejercicio8

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnMostrarUbicacion: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnMostrarUbicacion = findViewById(R.id.btnMostrarUbicacion)

        btnMostrarUbicacion.setOnClickListener {
            mostrarUbicacion()
        }
    }

    private fun mostrarUbicacion() {
        val latitud = 48.8584
        val longitud = 2.2945

        val uri = Uri.parse("geo:$latitud,$longitud?q=$latitud,$longitud(Torre Eiffel)")

        val intent = Intent(Intent.ACTION_VIEW, uri)

        if (intent.resolveActivity(packageManager) != null) {
            startActivity(intent)
        } else {
            val webUri = Uri.parse("https://maps.google.com/?q=$latitud,$longitud")
            val webIntent = Intent(Intent.ACTION_VIEW, webUri)
            startActivity(webIntent)
        }
    }
}