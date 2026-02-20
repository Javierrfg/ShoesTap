package com.example.shoestap.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shoestap.CartAdapter
import com.example.shoestap.databinding.FragmentCartBinding
import com.example.shoestap.model.CartManager

class CartFragment : Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    private lateinit var cartAdapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Preparamos la lista para verse de arriba hacia abajo
        binding.recyclerViewCart.layoutManager = LinearLayoutManager(requireContext())

        // 2. Obtenemos los zapatos guardados usando el CartManager
        val savedCart = CartManager.getCart(requireContext())

        // 3. Configuramos el adapter y le decimos qué hacer al presionar "Eliminar" un producto
        cartAdapter = CartAdapter(savedCart) { zapatoAEliminar ->
            CartManager.removeItem(requireContext(), zapatoAEliminar)
            // Actualizamos la vista automáticamente
            cartAdapter.updateData(CartManager.getCart(requireContext()))
            Toast.makeText(requireContext(), "${zapatoAEliminar.nombre} eliminado", Toast.LENGTH_SHORT).show()
        }

        binding.recyclerViewCart.adapter = cartAdapter

        // 4. Le damos vida al botón de vaciar todo el carrito
        binding.btnClearCart.setOnClickListener {
            CartManager.clearCart(requireContext())
            cartAdapter.updateData(emptyList()) // Vaciamos la pantalla automáticamente
            Toast.makeText(requireContext(), "Carrito vaciado", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}