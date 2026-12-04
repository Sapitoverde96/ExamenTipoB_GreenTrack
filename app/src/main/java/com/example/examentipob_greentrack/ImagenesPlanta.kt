package com.example.examentipob_greentrack

import java.io.Serializable

data class ImagenesPlanta(val nombre: String, val idImagen: Int) : Serializable {
    companion object {
        fun imagenDrawable(nombre: String): ImagenesPlanta {
            val id = when (nombre) {
                "planta_ficus" ->       R.drawable.planta_ficus
                "planta_monstera" ->    R.drawable.planta_monstera
                "planta_sansevieria" -> R.drawable.planta_sansevieria
                "planta_pothos" ->      R.drawable.planta_pothos
                "planta_cactus" ->      R.drawable.planta_cactus
                else ->                 R.drawable.ic_plant
            }
            return ImagenesPlanta(nombre, id)
        }
    }
}
