package com.example.ejercicio10

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import android.provider.ContactsContract
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnSeleccionarContacto: Button
    private lateinit var tvContactoSeleccionado: TextView

    private val PICK_CONTACT = 1001
    private val PERMISSION_REQUEST_CODE = 1002

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnSeleccionarContacto = findViewById(R.id.btnSeleccionarContacto)
        tvContactoSeleccionado = findViewById(R.id.tvContactoSeleccionado)

        btnSeleccionarContacto.setOnClickListener {
            verificarPermisoYSeleccionar()
        }
    }

    private fun verificarPermisoYSeleccionar() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_CONTACTS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            abrirSelectorContactos()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.READ_CONTACTS),
                PERMISSION_REQUEST_CODE
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when (requestCode) {
            PERMISSION_REQUEST_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    abrirSelectorContactos()
                } else {
                    Toast.makeText(this, "Permiso denegado", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun abrirSelectorContactos() {
        val intent = Intent(Intent.ACTION_PICK, ContactsContract.Contacts.CONTENT_URI)
        startActivityForResult(intent, PICK_CONTACT)
    }

    @Deprecated("Deprecated en nuevas versiones")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_CONTACT && resultCode == RESULT_OK) {
            val contactoUri = data?.data
            if (contactoUri != null) {
                val nombreContacto = obtenerNombreContacto(contactoUri)
                if (nombreContacto != null) {
                    tvContactoSeleccionado.text = "Contacto seleccionado:\n$nombreContacto"
                    Toast.makeText(this, "Seleccionaste: $nombreContacto", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun obtenerNombreContacto(contactoUri: Uri): String? {
        var cursor: Cursor? = null
        return try {
            cursor = contentResolver.query(
                contactoUri,
                arrayOf(ContactsContract.Contacts.DISPLAY_NAME),
                null,
                null,
                null
            )
            if (cursor != null && cursor.moveToFirst()) {
                val nombreIndex = cursor.getColumnIndex(ContactsContract.Contacts.DISPLAY_NAME)
                cursor.getString(nombreIndex)
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        } finally {
            cursor?.close()
        }
    }
}