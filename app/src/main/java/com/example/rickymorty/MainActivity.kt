package com.example.rickymorty

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rickymorty.APIService
import com.example.rickymorty.adapter.RMTempAdapter
import com.example.rickymorty.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var rmAdapter: RMTempAdapter
    private var temporadas = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        inicializarTemporadas()
        initRecyclerView()
    }

    private fun initRecyclerView() {
        rmAdapter = RMTempAdapter(temporadas)
        binding.rvTemporadas.layoutManager = LinearLayoutManager(this)
        binding.rvTemporadas.adapter = rmAdapter
    }

    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder().baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create()).build()
    }

    suspend fun getNumTemporadas(): Int {
        val temporadas = mutableSetOf<String>()
        var rym: String? = "https://rickandmortyapi.com/api/episode"
        while (rym != null) {
            val respuesta = getRetrofit().create(APIService::class.java).getEpisodios(rym)
            if (respuesta.isSuccessful) {
                val body = respuesta.body()
                body?.episodios?.forEach {
                    temporadas.add(it.episodio.substringBefore("E"))
                }
                rym = body?.info?.next
            } else {
                rym = null
            }
        }
        return temporadas.size
    }

    private fun inicializarTemporadas() {
        lifecycleScope.launch {
            val total = withContext(Dispatchers.IO) {
                getNumTemporadas()
            }
            withContext(Dispatchers.Main) {
                updateTemporadas(total)
            }
        }
    }

    private fun updateTemporadas(total: Int) {
        val listaNueva = (1..total).map { i -> "S0$i" }
        temporadas.clear()
        temporadas.addAll(listaNueva)
        rmAdapter.notifyDataSetChanged()
    }
}