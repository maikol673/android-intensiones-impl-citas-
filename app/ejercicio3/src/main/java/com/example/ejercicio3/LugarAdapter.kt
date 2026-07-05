package com.example.ejercicio3

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LugarAdapter(
    private val listaLugares: List<Lugar>
) : RecyclerView.Adapter<LugarAdapter.LugarViewHolder>() {

    class LugarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgLugar: ImageView = itemView.findViewById(R.id.imgLugar)
        val tvNombreLugar: TextView = itemView.findViewById(R.id.tvNombreLugar)
        val tvDescripcionLugar: TextView = itemView.findViewById(R.id.tvDescripcionLugar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LugarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.elemento_lugar, parent, false)
        return LugarViewHolder(view)
    }

    override fun onBindViewHolder(holder: LugarViewHolder, position: Int) {
        val lugar = listaLugares[position]
        holder.tvNombreLugar.text = lugar.nombre
        holder.tvDescripcionLugar.text = lugar.descripcion
        holder.imgLugar.setImageResource(lugar.imagen)

        // Al hacer clic en un elemento
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetalleLugarActivity::class.java)
            intent.putExtra("nombre", lugar.nombre)
            intent.putExtra("descripcion", lugar.descripcion)
            intent.putExtra("imagen", lugar.imagen)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listaLugares.size
}