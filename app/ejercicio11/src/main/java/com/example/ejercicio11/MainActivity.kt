package com.example.ejercicio11

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnAbrirArchivo: Button
    private lateinit var tvArchivoSeleccionado: TextView
    private var uriPdfSeleccionado: Uri? = null

    private val PICK_PDF = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnAbrirArchivo = findViewById(R.id.btnAbrirArchivo)
        tvArchivoSeleccionado = findViewById(R.id.tvArchivoSeleccionado)

        btnAbrirArchivo.setOnClickListener {
            abrirSelectorArchivos()
        }
    }

    private fun abrirSelectorArchivos() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "application/pdf"
        }

        try {
            selectorArchivosLauncher.launch(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No hay app para seleccionar archivos", Toast.LENGTH_SHORT).show()
        }
    }

    private val selectorArchivosLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            uriPdfSeleccionado = data?.data
            if (uriPdfSeleccionado != null) {
                val nombreArchivo = obtenerNombreArchivo(uriPdfSeleccionado!!)
                tvArchivoSeleccionado.text = "Archivo seleccionado:\n$nombreArchivo"
                tvArchivoSeleccionado.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))

                // Abrir el PDF automáticamente
                abrirPdf(uriPdfSeleccionado!!)
            }
        } else {
            Toast.makeText(this, "No seleccionaste ningún archivo", Toast.LENGTH_SHORT).show()
        }
    }

    private fun abrirPdf(uri: Uri) {
        try {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
            }
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No hay aplicaciones para abrir PDF", Toast.LENGTH_SHORT).show()
        }
    }

    private fun obtenerNombreArchivo(uri: Uri): String {
        var nombre = "PDF desconocido"
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            if (it.moveToFirst()) {
                val nombreIndex = it.getColumnIndex("_display_name")
                if (nombreIndex != -1) {
                    nombre = it.getString(nombreIndex)
                }
            }
        }
        return nombre
    }
}