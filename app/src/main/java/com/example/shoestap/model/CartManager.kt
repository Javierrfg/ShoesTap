package com.example.shoestap.model

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object CartManager {
    private const val PREFS_NAME = "CarritoPrefs"
    private const val CART_KEY = "mis_zapatos"

    // Obtener todos los zapatos guardados en el carrito
    fun getCart(context: Context): List<Item> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(CART_KEY, null)

        if (json == null) {
            return emptyList() // Si no hay nada guardado, devuelve una lista vacía
        }

        // Usamos Gson para convertir el texto guardado de vuelta a una lista de Zapatos
        val type = object : TypeToken<List<Item>>() {}.type
        return Gson().fromJson(json, type)
    }

    // Guardar la lista entera en SharedPreferences
    private fun saveCart(context: Context, cart: List<Item>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(cart)
        prefs.edit().putString(CART_KEY, json).apply()
    }

    // Agregar un solo zapato al carrito
    fun addItem(context: Context, item: Item) {
        val currentCart = getCart(context).toMutableList()
        currentCart.add(item)
        saveCart(context, currentCart)
    }

    // Eliminar un zapato específico
    fun removeItem(context: Context, item: Item) {
        val currentCart = getCart(context).toMutableList()
        currentCart.remove(item)
        saveCart(context, currentCart)
    }

    // Vaciar todo el carrito
    fun clearCart(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(CART_KEY).apply()
    }
}