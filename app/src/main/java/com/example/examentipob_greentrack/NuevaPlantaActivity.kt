package com.example.examentipob_greentrack

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examentipob_greentrack.databinding.ActivityNuevaPlantaBinding
import java.util.Calendar

class NuevaPlantaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNuevaPlantaBinding
    private val nombresImagen = listOf(
        "Imagen genérica",
        "Monstera",
        "Sansevieria",
        "Pothos",
        "Ficus",
        "Cactus"
    )
    private val drawablesImagen = listOf(
        "planta_generica",
        "planta_monstera",
        "planta_sansevieria",
        "planta_pothos",
        "planta_ficus",
        "planta_cactus"
    )
    private var imagenElegida = ImagenesPlanta.imagenDrawable("planta_generica")
    private var fecha = ""
    private var hora = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNuevaPlantaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.toolbar.setNavigationOnClickListener { finish() }

        val adapterImagenes = ArrayAdapter(this, android.R.layout.simple_list_item_1, nombresImagen)
        binding.actvImagen.setAdapter(adapterImagenes)
        binding.actvImagen.setOnItemClickListener { _, _, posicion, _ ->
            imagenElegida = ImagenesPlanta.imagenDrawable(drawablesImagen[posicion])
            binding.imgPreview.setImageResource(imagenElegida.idImagen)
        }
        binding.btnFecha.setOnClickListener { elegirFecha() }
        binding.btnHora.setOnClickListener { elegirHora() }
        binding.btnGuardar.setOnClickListener { guardarPlanta() }
    }

    private fun elegirFecha() {
        val hoy = Calendar.getInstance()
        DatePickerDialog(this, { _, ano, mes, dia ->
            fecha = String.format("%04d-%02d-%02d", ano, mes + 1, dia)
            binding.btnFecha.text =
                getString(R.string.fecha_elegida, String.format("%02d/%02d/%04d", dia, mes + 1, ano))
        },
            hoy.get(Calendar.YEAR),
            hoy.get(Calendar.MONTH),
            hoy.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun elegirHora() {
        val ahora = Calendar.getInstance()
        TimePickerDialog(this, { _, horas, minutos ->
            hora = String.format("%02d:%02d", horas, minutos)
            binding.btnHora.text = getString(R.string.hora_elegida, hora)
        },
            ahora.get(Calendar.HOUR_OF_DAY),
            ahora.get(Calendar.MINUTE),
            true
        ).show()
    }

    private fun guardarPlanta() {
        val nombre =    binding.etNombre.text.toString().trim()
        val ubicacion = binding.etUbicacion.text.toString().trim()
        val notas =     binding.etNotas.text.toString().trim()

        binding.tilNombre.error = if (nombre.isEmpty()) {
            getString(R.string.error_campo_obligatorio)
        } else { null }

        binding.tilUbicacion.error = if (ubicacion.isEmpty()) {
            getString(R.string.error_campo_obligatorio)
        } else { null }

        if (nombre.isEmpty() || ubicacion.isEmpty()) { return }
        if (fecha.isEmpty() || hora.isEmpty()) {
            Toast.makeText(
                this,
                R.string.error_fecha_hora,
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val planta = Planta(
            id = System.currentTimeMillis().toString(),
            nombre =            nombre,
            ubicacion =         ubicacion,
            notas =             notas,
            fechaUltimoRiego =  fecha,
            horaUltimoRiego =   hora,
            estadoSalud =       EstadoSalud.SALUDABLE,
            imagen =            imagenElegida
        )

        val datos = Intent()
        datos.putExtra(EXTRA_PLANTA, planta)
        setResult(RESULT_OK, datos)
        finish()
    }

    companion object {
        const val EXTRA_PLANTA = "planta"
    }
}
