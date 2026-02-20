package com.example.shoestap

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.shoestap.model.Item

// El adaptador recibe la lista de zapatos y una acción para cuando hagamos clic en uno
class ShoeAdapter(
    private val shoeList: List<Item>,
    private val onShoeClick: (Item) -> Unit
) : RecyclerView.Adapter<ShoeAdapter.ShoeViewHolder>() {

    // Esta clase interna busca los elementos visuales que creaste en el XML
    class ShoeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivShoeImage: ImageView = view.findViewById(R.id.ivShoeImage)
        val tvShoeName: TextView = view.findViewById(R.id.tvShoeName)
        val tvShoePrice: TextView = view.findViewById(R.id.tvShoePrice)
    }

    // Aquí le decimos qué diseño XML usar (item_shoe)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShoeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_shoe, parent, false)
        return ShoeViewHolder(view)
    }

    // Aquí mezclamos los datos con la vista
    override fun onBindViewHolder(holder: ShoeViewHolder, position: Int) {
        val shoe = shoeList[position]

        holder.tvShoeName.text = shoe.nombre
        holder.tvShoePrice.text = "$${shoe.precio}"

        // Usamos Glide para cargar la URL de la imagen en el ImageView
        Glide.with(holder.itemView.context)
            .load(shoe.urlImagen)
            .into(holder.ivShoeImage)

        // Configuramos el clic en toda la tarjeta
        holder.itemView.setOnClickListener {
            onShoeClick(shoe)
        }
    }

    // Le dice al adaptador cuántos zapatos hay en total
    override fun getItemCount(): Int {
        return shoeList.size
    }
}