package com.example.rickymorty

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rickymorty.APIService
import com.example.rickymorty.adapter.RMCharAdapter
import com.example.rickymorty.databinding.ActivityDetalleBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DetalleActivity : AppCompatActivity() {
    lateinit var b: ActivityDetalleBinding

    lateinit var rmChar : RMCharAdapter
    private val listaPersonajes = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        b = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(b.root)
        ViewCompat.setOnApplyWindowInsetsListener(b.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        getDetalle()
        initRecyclerView()
    }

    fun getDetalle() {
        val idEp = intent.getStringExtra("EXTRA_EP") ?: return
        lifecycleScope.launch(Dispatchers.IO) {
            val llamada = getRetrofit().create(APIService::class.java).getEpisodioIndividual(idEp)
            val body = llamada.body()
            withContext(Dispatchers.Main) {
                if (llamada.isSuccessful) {
                    b.tvNombreEp.text = body?.name
                    b.tvFecha.text = body?.fecha
                    b.tvEp.text = body?.episodio
                    listaPersonajes.clear()
                    listaPersonajes.addAll(body?.personajes ?: mutableListOf())
                    rmChar.notifyDataSetChanged()
                } else {
                    Toast.makeText(this@DetalleActivity, "Ha ocurrido un error", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }

    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder().baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create()).build()
    }

    fun initRecyclerView() {
        b.rvPersonajes.layoutManager = LinearLayoutManager(this)
        b.rvPersonajes.adapter = RMCharAdapter(listaPersonajes)
    }

}