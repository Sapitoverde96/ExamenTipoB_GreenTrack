package com.example.examentipob_greentrack

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examentipob_greentrack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PlantaAdapter
    private val listaPlantas = mutableListOf<Planta>()

    private val detalleLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resultado ->
        val datos = resultado.data
        if (resultado.resultCode == RESULT_OK && datos != null) {
            val planta = datos.getSerializableExtra(PlantaDetalleActivity.EXTRA_PLANTA, Planta::class.java)
            if (planta != null) actualizarPlanta(planta)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        adapter = PlantaAdapter(listaPlantas, ::abrirDetalle)
        binding.rvPlantas.layoutManager = LinearLayoutManager(this)
        binding.rvPlantas.adapter = adapter
        binding.swipeRefresh.setOnRefreshListener { ordenarLista() }

        binding.btnAnadir.setOnClickListener {
            nuevaPlantaLauncher.launch(Intent(this, NuevaPlantaActivity::class.java))
        }
        cargarLista()
    }

    private val nuevaPlantaLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resultado ->
        val datos = resultado.data
        if (resultado.resultCode == RESULT_OK && datos != null) {
            val planta = datos.getSerializableExtra(NuevaPlantaActivity.EXTRA_PLANTA, Planta::class.java)
            if (planta != null) {
                listaPlantas.add(planta)
                adapter.notifyItemInserted(listaPlantas.size - 1)
            }
        }
    }

    private fun abrirDetalle(planta: Planta) {
        val intent = Intent(this, PlantaDetalleActivity::class.java)
        intent.putExtra(PlantaDetalleActivity.EXTRA_PLANTA, planta)
        detalleLauncher.launch(intent)
    }

    private fun actualizarPlanta(plantaActualizada: Planta) {
        val posicion = listaPlantas.indexOfFirst { it.id == plantaActualizada.id }
        if (posicion == -1) return
        listaPlantas[posicion] = plantaActualizada
        adapter.notifyItemChanged(posicion)
    }
    private fun cargarLista() {
        listaPlantas.addAll(PlantaProvider.plantasDeEjemplo())
        adapter.notifyItemRangeInserted(0, listaPlantas.size)
    }

    private fun ordenarLista() {
        val ordenada = listaPlantas.sortedWith(
            compareBy(
                { it.estadoSalud == EstadoSalud.SALUDABLE },
                            { it.fechaUltimoRiego + " " + it.horaUltimoRiego }
            )
        )
        listaPlantas.clear()
        listaPlantas.addAll(ordenada)
        adapter.notifyItemRangeChanged(0, listaPlantas.size)
        binding.swipeRefresh.isRefreshing = false
    }
}
