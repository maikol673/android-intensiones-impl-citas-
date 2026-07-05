package com.example.ejercicio5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvProductoSeleccionado: TextView
    private lateinit var btnSeleccionar: Button

    private val listaProductos = listOf(
        Producto("Laptop Gaming", 1299.99),
        Producto("Smartphone Pro", 899.99),
        Producto("Tablet Ultra", 499.99),
        Producto("Audífonos Bluetooth", 129.99),
        Producto("Teclado Mecánico", 89.99),
        Producto("Mouse Ergonómico", 49.99),
        Producto("Monitor 4K", 399.99),
        Producto("Impresora Láser", 249.99)
    )
    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val nombre = data?.getStringExtra(ListaActivity.EXTRA_PRODUCTO_NOMBRE) ?: ""
            val precio = data?.getDoubleExtra(ListaActivity.EXTRA_PRODUCTO_PRECIO, 0.0) ?: 0.0

            tvProductoSeleccionado.text = "Producto seleccionado:\n$nombre\n$${String.format("%.2f", precio)}"
            tvProductoSeleccionado.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))

            Toast.makeText(this, "Seleccionaste: $nombre", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvProductoSeleccionado = findViewById(R.id.tvProductoSeleccionado)
        btnSeleccionar = findViewById(R.id.btnSeleccionar)

        btnSeleccionar.setOnClickListener {
            val intent = Intent(this, ListaActivity::class.java)
            intent.putExtra("lista_productos", ArrayList(listaProductos))
            launcher.launch(intent)
        }
    }
}