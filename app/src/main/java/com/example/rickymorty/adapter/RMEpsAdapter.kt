package com.example.rickymorty.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rickymorty.DetalleActivity
import com.example.rickymorty.R
import com.example.rickymorty.databinding.ItemRmepisodiosBinding

class RMEpsAdapter(private val episodios: List<Episodio>) :
    RecyclerView.Adapter<RMEpsAdapter.RMViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RMViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return RMViewHolder(
            layoutInflater.inflate(R.layout.item_rmepisodios, parent, false)
        )
    }

    override fun onBindViewHolder(holder: RMViewHolder, position: Int) {
        val item = episodios[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int = episodios.size

    class RMViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val b = ItemRmepisodiosBinding.bind(view)
        fun bind(ep: Episodio) {
            b.tvEpisodio.text = ep.name
            itemView.setOnClickListener {
                val contexto = itemView.context
                val intent = Intent(contexto, DetalleActivity::class.java)
                intent.putExtra("EXTRA_EP","${ep.id}")
                contexto.startActivity(intent)
            }
        }

    }
}
