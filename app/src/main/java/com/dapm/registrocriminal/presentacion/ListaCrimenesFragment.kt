package com.dapm.registrocriminal.presentacion

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.dapm.registrocriminal.databinding.FragmentListaCrimenesBinding
import com.dapm.registrocriminal.model.Crimen
import java.util.*

class ListaCrimenesFragment : Fragment() {

    private var _binding: FragmentListaCrimenesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListaCrimenesBinding.inflate(inflater, container, false)

        // Crear una lista de crímenes (para simular los datos)
        val crimenes = List(100) {
            Crimen(id = UUID.randomUUID(), titulo = "Crimen #$it", fecha = Date(), resuelto = it % 2 == 0)
        }

        val adapter = CrimenAdapter(crimenes)

        binding.recyclerViewCrimenes.layoutManager = LinearLayoutManager(context)
        binding.recyclerViewCrimenes.adapter = adapter

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}