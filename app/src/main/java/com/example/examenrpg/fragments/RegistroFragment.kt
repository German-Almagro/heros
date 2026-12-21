package com.example.examenrpg.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.examenrpg.R
import com.example.examenrpg.databinding.FragmentRegistroBinding
import com.example.examenrpg.viewmodels.RegistroUiEvent
import com.example.examenrpg.viewmodels.RegistroViewModel
import kotlinx.coroutines.launch

class RegistroFragment : Fragment() {
    private var _binding: FragmentRegistroBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RegistroViewModel by viewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegistroBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.uiState.collect { state ->
                        binding.tilNombre.error = state.nombreError
                        binding.tilPin.error = state.pinError
                        binding.btnEntrar.isVisible = state.isButtonVisible
                    }
                }
                launch {
                    viewModel.uiEvent.collect { event ->
                        when (event) {
                            is RegistroUiEvent.IrALista -> {
                                findNavController()
                                    .navigate(R.id.action_loginFragment_to_listFragment)
                            }
                        }
                    }
                }
            }
        }
        binding.etNombre.doOnTextChanged { text, _, _, _ ->
            viewModel.onNombreChanged(text.toString())
        }
        binding.etPin.doOnTextChanged { text, _, _, _ ->
            viewModel.onPinChanged(text.toString())
        }
        binding.btnEntrar.setOnClickListener {
            viewModel.onEntrarClicked()
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}