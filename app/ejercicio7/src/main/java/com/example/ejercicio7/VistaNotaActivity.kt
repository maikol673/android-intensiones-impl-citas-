package com.example.ejercicio7

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class VistaNotaActivity : AppCompatActivity() {

    private lateinit var nota: Nota
    private lateinit var tvTitulo: TextView
    private lateinit var tvContenido: TextView

    private val editarLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val titulo = data?.getStringExtra("titulo") ?: ""
            val contenido = data?.getStringExtra("contenido") ?: ""

            if (titulo.isNotEmpty() && contenido.isNotEmpty()) {
                nota = Nota(nota.id, titulo, contenido)
                actualizarVista()
                Toast.makeText(this, "Nota actualizada", Toast.LENGTH_SHORT).show()

                // Devolver resultado a ListaNotasActivity
                val resultIntent = Intent().apply {
                    putExtra("id", nota.id)
                    putExtra("titulo", titulo)
                    putExtra("contenido", contenido)
                }
                setResult(Activity.RESULT_OK, resultIntent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vista_nota)

        tvTitulo = findViewById(R.id.tvTituloVista)
        tvContenido = findViewById(R.id.tvContenidoVista)

        nota = intent.getSerializableExtra("nota") as? Nota
            ?: Nota(0, "Sin título", "Sin contenido")

        actualizarVista()

        supportActionBar?.title = nota.titulo
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun actualizarVista() {
        tvTitulo.text = nota.titulo
        tvContenido.text = nota.contenido
        supportActionBar?.title = nota.titulo
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_vista_nota, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_editar -> {
                val intent = Intent(this, EdicionNotaActivity::class.java)
                intent.putExtra("nota", nota)
                editarLauncher.launch(intent)
                true
            }
            R.id.action_compartir -> {
                compartirNota()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun compartirNota() {
        val textoCompartir = "${nota.titulo}\n\n${nota.contenido}"

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, nota.titulo)
            putExtra(Intent.EXTRA_TEXT, textoCompartir)
        }

        startActivity(Intent.createChooser(intent, "Compartir nota vía"))
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}