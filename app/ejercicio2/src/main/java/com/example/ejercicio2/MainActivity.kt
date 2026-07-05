package com.example.ejercicio2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listaProductos = listOf(
            Producto("Laptop Gaming", R.drawable.laptop),
            Producto("Smartphone Pro", R.drawable.smartphone),
            Producto("Tablet Ultra", R.drawable.tablet),
            Producto("Audífonos Bluetooth", R.drawable.audifonos),
            Producto("Teclado Mecánico", R.drawable.teclado)
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewProductos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = ProductoAdapter(listaProductos)
        recyclerView.adapter = adapter
    }
}