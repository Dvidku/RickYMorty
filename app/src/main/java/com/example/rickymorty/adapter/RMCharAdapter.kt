package com.example.rickymorty.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rickymorty.R
import com.example.rickymorty.databinding.ItemRmdetalleBinding
import com.squareup.picasso.Picasso

class RMCharAdapter(private val listaPersonajes: List<String>) : RecyclerView.Adapter<RMCharAdapter.RMViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RMCharAdapter.RMViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return RMViewHolder(
            layoutInflater.inflate(R.layout.item_rmepisodios, parent, false)
        )
    }

    override fun onBindViewHolder(holder: RMCharAdapter.RMViewHolder, position: Int) {
        val item = listaPersonajes[position]
        holder.bind(item)
    }
    override fun getItemCount(): Int = listaPersonajes.size


    class RMViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val b = ItemRmdetalleBinding.bind(view)
        fun bind(imagen: String) {
            Picasso.get().load(imagen).into(b.ivPersonaje)
        }
    }
}

