package com.example.shoestap.presenter

import com.example.shoestap.model.Item

interface ShoeContract {
    // Estas son las reglas para la Pantalla (View)
    interface View {
        fun showShoes(shoes: List<Item>) // Obliga a la pantalla a tener una función para mostrar la lista
    }

    // Estas son las reglas para el Presentador (Presenter)
    interface Presenter {
        fun getShoes() // Obliga al presentador a tener una función para pedir los zapatos
    }
}