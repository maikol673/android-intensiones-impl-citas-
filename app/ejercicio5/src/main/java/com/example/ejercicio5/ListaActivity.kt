package com.example.ejercicio5

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PRODUCTO_NOMBRE = "producto_nombre"
        const val EXTRA_PRODUCTO_PRECIO = "producto_precio"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val listaProductos = intent.getSerializableExtra("lista_productos") as? List<Producto>
            ?: emptyList()

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewProductos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = ProductoAdapter(listaProductos) { productoSeleccionado ->

            val resultIntent = Intent().apply {
                putExtra(EXTRA_PRODUCTO_NOMBRE, productoSeleccionado.nombre)
                putExtra(EXTRA_PRODUCTO_PRECIO, productoSeleccionado.precio)
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }

        recyclerView.adapter = adapter

        supportActionBar?.title = "Selecciona un producto"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}