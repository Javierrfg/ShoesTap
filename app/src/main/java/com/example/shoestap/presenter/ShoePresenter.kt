package com.example.shoestap.presenter

import com.example.shoestap.model.ShoeProvider

// El presentador recibe la "View" (la pantalla) para poder enviarle cosas
class ShoePresenter(private val view: ShoeContract.View) : ShoeContract.Presenter {

    override fun getShoes() {
        // 1. Va a buscar la lista de zapatos a tu archivo ShoeProvider
        val list = ShoeProvider.returnShoeList()

        // 2. Le entrega esa lista a la pantalla para que la dibuje
        view.showShoes(list)
    }
}