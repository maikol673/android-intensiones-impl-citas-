package com.example.ejercicio3

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalleLugarActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "nombre"
        const val EXTRA_DESCRIPCION = "descripcion"
        const val EXTRA_IMAGEN = "imagen"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_lugar)


        val nombre = intent.getStringExtra(EXTRA_NOMBRE) ?: "Sin nombre"
        val descripcion = intent.getStringExtra(EXTRA_DESCRIPCION) ?: "Sin descripción"
        val imagen = intent.getIntExtra(EXTRA_IMAGEN, R.drawable.lugar1)


        val tvNombre = findViewById<TextView>(R.id.tvNombreDetalle)
        val tvDescripcion = findViewById<TextView>(R.id.tvDescripcionDetalle)
        val imgLugar = findViewById<ImageView>(R.id.imgDetalle)

        tvNombre.text = nombre
        tvDescripcion.text = descripcion
        imgLugar.setImageResource(imagen)


        supportActionBar?.title = nombre
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }


    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}