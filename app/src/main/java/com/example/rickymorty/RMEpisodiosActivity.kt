package com.example.rickymorty

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rickymorty.APIService
import com.example.rickymorty.adapter.Episodio
import com.example.rickymorty.adapter.RMEpsAdapter
import com.example.rickymorty.databinding.RmepisodiosBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RMEpisodiosActivity : AppCompatActivity() {
    private lateinit var b: RmepisodiosBinding
    private lateinit var rmAdapter: RMEpsAdapter
    private val listaEps = mutableListOf<Episodio>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        b = RmepisodiosBinding.inflate(layoutInflater)
        setContentView(b.root)
        ViewCompat.setOnApplyWindowInsetsListener(b.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        getEps()
        initRecyclerView()
    }
    fun initRecyclerView() {
        rmAdapter = RMEpsAdapter(listaEps)
        b.rvEpisodios.layoutManager = LinearLayoutManager(this)
        b.rvEpisodios.adapter = rmAdapter
    }
    private fun getEps() {
        val temp = intent.getStringExtra("EXTRA_TEMP") ?: "S01"
        lifecycleScope.launch(Dispatchers.IO) {
            val llamada =
                getRetrofit().create(APIService::class.java).getEpisodios("episode?episode=$temp")
            val body = llamada.body()
            withContext(Dispatchers.Main) {
                if (llamada.isSuccessful) {
                    val episodios = body?.episodios ?: mutableListOf()
                    listaEps.clear()
                    listaEps.addAll(episodios)
                    rmAdapter.notifyDataSetChanged()
                } else {
                    Toast.makeText(
                        this@RMEpisodiosActivity,
                        "Error al cargar los episodios",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder().baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create()).build()
    }
}