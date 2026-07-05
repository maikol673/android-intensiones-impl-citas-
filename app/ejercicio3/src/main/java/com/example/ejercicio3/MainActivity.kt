package com.example.ejercicio3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listaLugares = listOf(
            Lugar(
                "Machu Picchu",
                "Antigua ciudad inca ubicada en las montañas de los Andes en Perú.",
                R.drawable.lugar1
            ),
            Lugar(
                "Cristo Redentor",
                "Estatua icónica de Jesucristo en Río de Janeiro, Brasil.",
                R.drawable.lugar2
            ),
            Lugar(
                "Chichén Itzá",
                "Ciudad maya famosa por su pirámide El Castillo en México.",
                R.drawable.lugar3
            ),
            Lugar(
                "Coliseo Romano",
                "Anfiteatro histórico en el centro de Roma, Italia.",
                R.drawable.lugar4
            ),
            Lugar(
                "Torre Eiffel",
                "Torre de hierro ubicada en París, símbolo de Francia.",
                R.drawable.lugar5
            )
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewLugares)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = LugarAdapter(listaLugares)
    }
}