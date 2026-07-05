package com.example.ejercicio7

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EdicionNotaActivity : AppCompatActivity() {

    private lateinit var etTitulo: EditText
    private lateinit var etContenido: EditText
    private lateinit var btnGuardar: Button

    private var notaEditando: Nota? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edicion_nota)

        etTitulo = findViewById(R.id.etTitulo)
        etContenido = findViewById(R.id.etContenido)
        btnGuardar = findViewById(R.id.btnGuardar)

        // Verificar si estamos editando
        notaEditando = intent.getSerializableExtra("nota") as? Nota

        if (notaEditando != null) {
            supportActionBar?.title = "Editar Nota"
            etTitulo.setText(notaEditando?.titulo)
            etContenido.setText(notaEditando?.contenido)
        } else {
            supportActionBar?.title = "Nueva Nota"
        }

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        btnGuardar.setOnClickListener {
            val titulo = etTitulo.text.toString().trim()
            val contenido = etContenido.text.toString().trim()

            if (titulo.isEmpty()) {
                etTitulo.error = "Ingresa un título"
                return@setOnClickListener
            }

            if (contenido.isEmpty()) {
                etContenido.error = "Ingresa un contenido"
                return@setOnClickListener
            }

            val resultIntent = Intent().apply {
                putExtra("titulo", titulo)
                putExtra("contenido", contenido)
                if (notaEditando != null) {
                    putExtra("id", notaEditando?.id ?: -1)
                }
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}