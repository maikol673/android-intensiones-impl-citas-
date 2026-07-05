package com.example.ejercicio7

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaNotasActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NotaAdapter
    private var listaNotas = mutableListOf<Nota>()
    private var contadorId = 1


    private fun cargarNotasEjemplo() {
        listaNotas.addAll(
            listOf(
                Nota(contadorId++, "Compras", "Comprar leche, pan y huevos"),
                Nota(contadorId++, "Estudiar", "Repasar todo lo de android estudio"),
                Nota(contadorId++, "Ejercicio", "Hacer 30 minutos de ejercicio")
            )
        )
    }

    private val crearNotaLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val titulo = data?.getStringExtra("titulo") ?: ""
            val contenido = data?.getStringExtra("contenido") ?: ""
            if (titulo.isNotEmpty() && contenido.isNotEmpty()) {
                val nuevaNota = Nota(contadorId++, titulo, contenido)
                listaNotas.add(nuevaNota)
                adapter.actualizarLista(listaNotas)
            }
        }
    }

    private val editarNotaLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val id = data?.getIntExtra("id", -1) ?: -1
            val titulo = data?.getStringExtra("titulo") ?: ""
            val contenido = data?.getStringExtra("contenido") ?: ""

            if (id != -1 && titulo.isNotEmpty() && contenido.isNotEmpty()) {
                val index = listaNotas.indexOfFirst { it.id == id }
                if (index != -1) {
                    listaNotas[index] = Nota(id, titulo, contenido)
                    adapter.actualizarLista(listaNotas)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_notas)

        supportActionBar?.title = "Mis Notas"

        cargarNotasEjemplo()

        recyclerView = findViewById(R.id.recyclerViewNotas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = NotaAdapter(listaNotas) { nota ->
            val intent = Intent(this, VistaNotaActivity::class.java)
            intent.putExtra("nota", nota)
            startActivity(intent)
        }
        recyclerView.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        adapter.actualizarLista(listaNotas)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_lista_notas, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_nueva_nota -> {
                val intent = Intent(this, EdicionNotaActivity::class.java)
                crearNotaLauncher.launch(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}