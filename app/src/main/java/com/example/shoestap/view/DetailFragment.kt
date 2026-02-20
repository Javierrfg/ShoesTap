package com.example.shoestap.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.shoestap.databinding.FragmentDetailBinding
import com.example.shoestap.model.Item

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val zapatoSeleccionado = arguments?.getSerializable("shoe") as? Item

        // Si el zapato llegó bien, mostramos sus datos
        zapatoSeleccionado?.let { zapato ->
            binding.tvDetailName.text = zapato.nombre
            binding.tvDetailPrice.text = "$${zapato.precio}"

            // Usamos Glide para la imagen
            Glide.with(this)
                .load(zapato.urlImagen)
                .into(binding.ivDetailImage)

            // Configuramos el clic del botón para que guarde el producto
            binding.btnAddCart.setOnClickListener {
                // Llamamos a nuestro CartManager para que lo guarde usando SharedPreferences
                com.example.shoestap.model.CartManager.addItem(requireContext(), zapato)

                Toast.makeText(requireContext(), "${zapato.nombre} agregado al carrito", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}