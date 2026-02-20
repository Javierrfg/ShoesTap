package com.example.shoestap.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shoestap.R
import com.example.shoestap.ShoeAdapter
import com.example.shoestap.databinding.FragmentHomeBinding
import com.example.shoestap.model.Item
import com.example.shoestap.presenter.ShoeContract
import com.example.shoestap.presenter.ShoePresenter

class HomeFragment : Fragment(), ShoeContract.View {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var presenter: ShoePresenter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerViewShoes.layoutManager = LinearLayoutManager(requireContext())

        presenter = ShoePresenter(this)
        presenter.getShoes()

        // Configurar botón para ir al carrito
        binding.btnGoToCart.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_cart)
        }
    }

    override fun showShoes(shoes: List<Item>) {
        val adapter = ShoeAdapter(shoes) { zapatoSeleccionado ->

            val bundle = Bundle()
            bundle.putSerializable("shoe", zapatoSeleccionado)

            findNavController().navigate(R.id.action_home_to_detail, bundle)
        }

        binding.recyclerViewShoes.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}