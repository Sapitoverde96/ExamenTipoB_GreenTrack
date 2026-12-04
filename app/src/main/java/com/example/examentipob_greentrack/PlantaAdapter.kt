package com.example.examentipob_greentrack

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examentipob_greentrack.databinding.PlantaCardBinding

class PlantaAdapter(
    private val plantas: List<Planta>,
    private val onClick: (Planta) -> Unit) : RecyclerView.Adapter<PlantaAdapter.PlantaViewHolder>() {
    class PlantaViewHolder(val binding: PlantaCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantaViewHolder {
        val binding = PlantaCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PlantaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlantaViewHolder, posicion: Int) {
        val planta = plantas[posicion]
        val context = holder.binding.root.context
        holder.binding.imgPlanta.setImageResource(planta.imagen.idImagen)
        holder.binding.tvNombre.text = planta.nombre
        holder.binding.tvUbicacion.text = planta.ubicacion

        val fechaSeparadas = planta.fechaUltimoRiego.split("-")
        val fecha = "${fechaSeparadas[2]}/${fechaSeparadas[1]}/${fechaSeparadas[0]}"
        holder.binding.tvUltimoRiego.text = context.getString(R.string.ultimo_riego, fecha, planta.horaUltimoRiego)

        if (planta.estadoSalud == EstadoSalud.SALUDABLE) {
            holder.binding.tvEstado.text = context.getString(R.string.saludable)
            holder.binding.tvEstado.setBackgroundResource(R.drawable.bg_status_healthy)
            holder.binding.tvEstado.setTextColor(context.getColor(R.color.exito_texto))
        } else {
            holder.binding.tvEstado.text = context.getString(R.string.necesita_atencion)
            holder.binding.tvEstado.setBackgroundResource(R.drawable.bg_status_warning)
            holder.binding.tvEstado.setTextColor(context.getColor(R.color.aviso_texto))
        }

        holder.binding.root.setOnClickListener { onClick(planta) }
    }

    override fun getItemCount(): Int = plantas.size
}
