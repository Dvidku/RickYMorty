package com.example.rickymorty.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rickymorty.databinding.ItemRmtemporadasBinding
import com.example.rickymorty.R
import com.example.rickymorty.RMEpisodiosActivity

class RMTempAdapter(private val temporadas: List<String>) :
    RecyclerView.Adapter<RMTempAdapter.RMViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): RMViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return RMViewHolder(
            layoutInflater
                .inflate(R.layout.item_rmtemporadas, parent, false)
        )
    }

    override fun onBindViewHolder(
        holder: RMViewHolder, position: Int
    ) {
        val item = temporadas[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int = temporadas.size
    class RMViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val b = ItemRmtemporadasBinding.bind(view)
        fun bind(temporada: String) {
            b.tvTemporada.text = temporada
            itemView.setOnClickListener {
                val contexto = itemView.context
                val intent = Intent(contexto, RMEpisodiosActivity::class.java)
                intent.putExtra("EXTRA_TEMP", temporada)
                contexto.startActivity(intent)
            }
        }

    }
}








