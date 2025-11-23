package com.example.coffeeorderapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.coffeeorderapp.databinding.FragmentOrderBinding
import com.google.android.material.snackbar.Snackbar

class OrderFragment : Fragment() {

    private var _binding: FragmentOrderBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.fabOrder.setOnClickListener {
            val coffee = getSelectedCoffee() ?: run {
                Snackbar.make(binding.root, "Оберіть каву!", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val options = getSelectedOptions()
            val temperature = if (binding.switchHot.isChecked) "гаряча" else "звичайна"

            val orderText = buildString {
                append("Ваше замовлення: $coffee, $temperature")
                if (options.isNotEmpty()) {
                    append(", додатки: ${options.joinToString(", ")}")
                } else {
                    append(", без додатків")
                }
            }

            Snackbar.make(binding.root, orderText, Snackbar.LENGTH_LONG).show()

        }
    }

    private fun getSelectedCoffee(): String? {
        val selectedRadioId = binding.radioCoffeeGroup.checkedRadioButtonId
        if (selectedRadioId != -1) {
            return when (selectedRadioId) {
                binding.rbAmericano.id -> "Американо"
                binding.rbLatte.id -> "Латте"
                binding.rbCappuccino.id -> "Капучино"
                else -> null
            }
        }

        val selectedChipId = binding.coffeeGroup.checkedChipId
        return when (selectedChipId) {
            binding.chipAmericano.id -> "Американо"
            binding.chipLatte.id -> "Латте"
            binding.chipCappuccino.id -> "Капучино"
            binding.chipEspresso.id -> "Еспресо"
            else -> null
        }
    }

    private fun getSelectedOptions(): List<String> {
        val options = mutableListOf<String>()
        if (binding.cbMilk.isChecked) options.add("молоко")
        if (binding.cbSugar.isChecked) options.add("цукор")
        return options
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
