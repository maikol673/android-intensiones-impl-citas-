package com.example.ejercicio6

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class DetalleContactoActivity : AppCompatActivity() {

    private lateinit var contacto: Contacto
    private lateinit var tvNombre: TextView
    private lateinit var tvTelefono: TextView

    // Lanzar actividad de edición
    private val editarLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val nombre = data?.getStringExtra("nombre") ?: ""
            val telefono = data?.getStringExtra("telefono") ?: ""

            if (nombre.isNotEmpty() && telefono.isNotEmpty()) {
                contacto = Contacto(contacto.id, nombre, telefono)
                actualizarVista()
                Toast.makeText(this, "Contacto actualizado", Toast.LENGTH_SHORT).show()

                // Devolver resultado a MainActivity
                val resultIntent = Intent().apply {
                    putExtra("id", contacto.id)
                    putExtra("nombre", nombre)
                    putExtra("telefono", telefono)
                }
                setResult(Activity.RESULT_OK, resultIntent)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_contacto)

        tvNombre = findViewById(R.id.tvNombreDetalle)
        tvTelefono = findViewById(R.id.tvTelefonoDetalle)

        // Recibir el contacto de MainActivity
        contacto = intent.getSerializableExtra("contacto") as? Contacto
            ?: Contacto(0, "Desconocido", "000-0000")

        actualizarVista()

        supportActionBar?.title = contacto.nombre
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun actualizarVista() {
        tvNombre.text = contacto.nombre
        tvTelefono.text = contacto.telefono
    }

    // OptionsMenu (Editar y Eliminar)
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_detalle, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_editar -> {
                val intent = Intent(this, EditarContactoActivity::class.java)
                intent.putExtra("contacto", contacto)
                editarLauncher.launch(intent)
                true
            }
            R.id.action_eliminar -> {
                // Eliminar contacto
                val resultIntent = Intent().apply {
                    putExtra("eliminar_id", contacto.id)
                }
                setResult(Activity.RESULT_OK, resultIntent)
                Toast.makeText(this, "Contacto eliminado: ${contacto.nombre}", Toast.LENGTH_SHORT).show()
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}