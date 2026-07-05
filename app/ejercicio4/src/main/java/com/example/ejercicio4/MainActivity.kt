package com.example.ejercicio4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var etItem: EditText
    private lateinit var btnAgregar: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ItemAdapter
    private val listaItems = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etItem = findViewById(R.id.etItem)
        btnAgregar = findViewById(R.id.btnAgregar)
        recyclerView = findViewById(R.id.recyclerViewItems)

        listaItems.add("Ejemplo 1")
        listaItems.add("Ejemplo 2")
        listaItems.add("Ejemplo 3")

        adapter = ItemAdapter(listaItems)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAgregar.setOnClickListener {
            val nuevoItem = etItem.text.toString().trim()

            if (nuevoItem.isNotEmpty()) {
                adapter.agregarItem(nuevoItem)
                etItem.text.clear()
                recyclerView.smoothScrollToPosition(listaItems.size - 1)
            } else {
                Toast.makeText(this, "Por favor escribe algo", Toast.LENGTH_SHORT).show()
            }
        }
    }
}