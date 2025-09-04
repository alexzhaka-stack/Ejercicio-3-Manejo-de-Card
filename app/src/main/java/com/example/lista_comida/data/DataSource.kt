package com.example.lista_comida.data

import com.example.lista_comida.R
import com.example.lista_comida.model.Platillo

class DataSource {
    fun loadPlatillos(): List<Platillo>{
        return listOf<Platillo>(
            Platillo(R.string.desayuno, R.drawable.desayuno, R.string.desayuno_precio,R.string.desayuno_oferta),
            Platillo(R.string.hamburger, R.drawable.hamburger, R.string.hamburger_precio,R.string.hamburger_oferta),
            Platillo(R.string.pizza, R.drawable.pizza, R.string.pizza_precio,R.string.pizza_oferta),
            Platillo(R.string.postre, R.drawable.postre,R.string.postre_precio,R.string.postre_oferta),
            Platillo(R.string.pozole, R.drawable.pozole,R.string.pozole_precio,R.string.pozole_oferta),
            Platillo(R.string.tacos, R.drawable.tacos,R.string.tacos_precio,R.string.tacos_oferta),
        )
    }
}