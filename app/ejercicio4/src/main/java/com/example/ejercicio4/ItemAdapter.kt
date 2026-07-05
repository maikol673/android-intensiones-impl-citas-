package com.example.ejercicio4

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(
    private val listaItems: MutableList<String>
) : RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvItem: TextView = itemView.findViewById(R.id.tvItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lista, parent, false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = listaItems[position]
        holder.tvItem.text = item


        holder.itemView.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Seleccionaste: ${item}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = listaItems.size


    fun agregarItem(nuevoItem: String) {
        listaItems.add(nuevoItem)
        notifyItemInserted(listaItems.size - 1)  // Notifica que se agregó al final
    }
}