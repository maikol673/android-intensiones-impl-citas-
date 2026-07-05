package com.example.ejercicio1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val listaNombres = listOf(
            "Ana Martínez",
            "Carlos López",
            "María García",
            "José Rodríguez",
            "Laura Fernández",
            "David Sánchez",
            "Elena González",
            "Miguel Pérez",
            "Sofia Ruiz",
            "Javier Díaz"
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val adapter = PersonaAdapter(listaNombres)

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = adapter
    }
}