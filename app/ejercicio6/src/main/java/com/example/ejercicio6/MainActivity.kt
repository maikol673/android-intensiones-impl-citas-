package com.example.ejercicio6

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactoAdapter
    private var listaContactos = mutableListOf<Contacto>()
    private var contadorId = 4

    private fun cargarContactosEjemplo() {
        listaContactos.addAll(
            listOf(
                Contacto(1, "Ana Martínez", "555-1234"),
                Contacto(2, "Carlos López", "555-5678"),
                Contacto(3, "María García", "555-9012")
            )
        )
    }

    private val crearContactoLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val nombre = data?.getStringExtra("nombre") ?: ""
            val telefono = data?.getStringExtra("telefono") ?: ""
            if (nombre.isNotEmpty() && telefono.isNotEmpty()) {
                val nuevoContacto = Contacto(contadorId++, nombre, telefono)
                listaContactos.add(nuevoContacto)
                adapter.actualizarLista(listaContactos)
            }
        }
    }

    private val detalleLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val idEditado = data?.getIntExtra("id", -1) ?: -1
            val nombreEditado = data?.getStringExtra("nombre") ?: ""
            val telefonoEditado = data?.getStringExtra("telefono") ?: ""

            if (idEditado != -1 && nombreEditado.isNotEmpty() && telefonoEditado.isNotEmpty()) {
                val index = listaContactos.indexOfFirst { it.id == idEditado }
                if (index != -1) {
                    listaContactos[index] = Contacto(idEditado, nombreEditado, telefonoEditado)
                    adapter.actualizarLista(listaContactos)
                }
            }

            val idEliminado = data?.getIntExtra("eliminar_id", -1) ?: -1
            if (idEliminado != -1) {
                listaContactos.removeAll { it.id == idEliminado }
                adapter.actualizarLista(listaContactos)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Mis Contactos"

        cargarContactosEjemplo()

        recyclerView = findViewById(R.id.recyclerViewContactos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = ContactoAdapter(listaContactos) { contacto ->
            val intent = Intent(this, DetalleContactoActivity::class.java)
            intent.putExtra("contacto", contacto)
            detalleLauncher.launch(intent)
        }
        recyclerView.adapter = adapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_nuevo_contacto -> {
                val intent = Intent(this, EditarContactoActivity::class.java)
                crearContactoLauncher.launch(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}