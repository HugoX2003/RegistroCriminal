package com.dapm.registrocriminal.presentacion

import android.os.Bundle
import android.view.LayoutInflater
// DESAFÍO: Importación de DateFormat para formatear fechas personalizadas
import android.text.format.DateFormat
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import com.dapm.registrocriminal.databinding.FragmentCrimenBinding
import com.dapm.registrocriminal.model.Crimen
import java.util.Date
import java.util.UUID

class CrimenFragment : Fragment() {

    private lateinit var crimen: Crimen

    private var _binding: FragmentCrimenBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        crimen = Crimen(
            id = UUID.randomUUID(),
            titulo = "",
            fecha = Date(),
            resuelto = false
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCrimenBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.txtTituloCrimen.doOnTextChanged { texto, _, _, _ ->
            crimen = crimen.copy(titulo = texto?.toString().orEmpty())
        }

        binding.btnFechaCrimen.apply {
            // DESAFÍO: Formato personalizado de fecha usando android.text.format.DateFormat
            // Antes: text = crimen.fecha.toString() (mostraba Timestamp completo)
            // Ahora: formato legible dd/MM/yyyy HH:mm (ejemplo: 28/10/2025 14:30)
            text = DateFormat.format("dd/MM/yyyy HH:mm", crimen.fecha)
        }

        binding.chkCrimenResuelto.setOnCheckedChangeListener { _, seleccionado ->
            crimen = crimen.copy(resuelto = seleccionado)
            crimen = crimen.copy(resuelto = seleccionado)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}