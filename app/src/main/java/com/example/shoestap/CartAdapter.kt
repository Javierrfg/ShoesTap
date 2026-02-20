package com.example.shoestap

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shoestap.model.Item

class CartAdapter(
    private var cartList: List<Item>,
    // Esta función se ejecutará cuando presionemos el botón "Eliminar"
    private val onRemoveClick: (Item) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivCartImage: ImageView = view.findViewById(R.id.ivCartImage)
        val tvCartName: TextView = view.findViewById(R.id.tvCartName)
        val tvCartPrice: TextView = view.findViewById(R.id.tvCartPrice)
        val btnRemoveItem: Button = view.findViewById(R.id.btnRemoveItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartList[position]

        holder.tvCartName.text = item.nombre
        holder.tvCartPrice.text = "$${item.precio}"

        // Cargamos la imagen con Glide
        Glide.with(holder.itemView.context)
            .load(item.urlImagen)
            .into(holder.ivCartImage)

        // Le damos vida al botón rojo de eliminar
        holder.btnRemoveItem.setOnClickListener {
            onRemoveClick(item)
        }
    }

    override fun getItemCount(): Int {
        return cartList.size
    }

    // Esta función permite actualizar la lista en la pantalla automáticamente tras borrar algo
    fun updateData(newList: List<Item>) {
        cartList = newList
        notifyDataSetChanged()
    }
}