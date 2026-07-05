package com.example.ejercicio6

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditarContactoActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etTelefono: EditText
    private lateinit var btnGuardar: Button

    private var contactoEditando: Contacto? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar_contacto)

        etNombre = findViewById(R.id.etNombre)
        etTelefono = findViewById(R.id.etTelefono)
        btnGuardar = findViewById(R.id.btnGuardar)

        // Verificar si estamos editando o creando
        contactoEditando = intent.getSerializableExtra("contacto") as? Contacto

        if (contactoEditando != null) {
            // Modo edición: cargar datos existentes
            supportActionBar?.title = "Editar Contacto"
            etNombre.setText(contactoEditando?.nombre)
            etTelefono.setText(contactoEditando?.telefono)
        } else {
            // Modo creación
            supportActionBar?.title = "Nuevo Contacto"
        }

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val telefono = etTelefono.text.toString().trim()

            if (nombre.isEmpty()) {
                etNombre.error = "Ingresa un nombre"
                return@setOnClickListener
            }

            if (telefono.isEmpty()) {
                etTelefono.error = "Ingresa un teléfono"
                return@setOnClickListener
            }


            val resultIntent = Intent().apply {
                putExtra("nombre", nombre)
                putExtra("telefono", telefono)
                if (contactoEditando != null) {
                    putExtra("id", contactoEditando?.id ?: -1)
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