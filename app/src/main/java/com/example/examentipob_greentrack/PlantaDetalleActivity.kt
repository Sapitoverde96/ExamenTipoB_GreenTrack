package com.example.examentipob_greentrack

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examentipob_greentrack.databinding.ActivityPlantaDetalleBinding

class PlantaDetalleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPlantaDetalleBinding
    private lateinit var planta: Planta
    private lateinit var estadoActual: EstadoSalud

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPlantaDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.toolbar.setNavigationOnClickListener { finish() }

        planta = intent.getSerializableExtra(EXTRA_PLANTA, Planta::class.java) ?: return
        estadoActual = planta.estadoSalud

        binding.imgPlanta.setImageResource(planta.imagen.idImagen)
        binding.tvNombre.text = planta.nombre
        binding.tvUbicacion.text = planta.ubicacion

        val fechaSeparada = planta.fechaUltimoRiego.split("-")
        val fecha = "${fechaSeparada[2]}/${fechaSeparada[1]}/${fechaSeparada[0]}"
        binding.tvUltimoRiego.text = getString(R.string.ultimo_riego, fecha, planta.horaUltimoRiego)
        binding.tvNotas.text = planta.notas
        mostrarEstado()

        binding.btnCambiarEstado.setOnClickListener {
            estadoActual = if (estadoActual == EstadoSalud.SALUDABLE) {
                EstadoSalud.NECESITA_ATENCION
            } else {
                EstadoSalud.SALUDABLE
            }
            mostrarEstado()
        }

        binding.btnGuardar.setOnClickListener {
            val datos = Intent()
            datos.putExtra(EXTRA_PLANTA, planta.copy(estadoSalud = estadoActual))
            setResult(RESULT_OK, datos)
            finish()
        }
    }

    private fun mostrarEstado() {
        if (estadoActual == EstadoSalud.SALUDABLE) {
            binding.tvEstado.text = getString(R.string.saludable)
            binding.tvEstado.setBackgroundResource(R.drawable.bg_status_healthy)
            binding.tvEstado.setTextColor(getColor(R.color.exito_texto))
            binding.btnCambiarEstado.text = getString(R.string.marcar_necesita_atencion)
        } else {
            binding.tvEstado.text = getString(R.string.necesita_atencion)
            binding.tvEstado.setBackgroundResource(R.drawable.bg_status_warning)
            binding.tvEstado.setTextColor(getColor(R.color.aviso_texto))
            binding.btnCambiarEstado.text = getString(R.string.marcar_saludable)
        }
    }

    companion object {
        const val EXTRA_PLANTA = "planta"
    }
}
