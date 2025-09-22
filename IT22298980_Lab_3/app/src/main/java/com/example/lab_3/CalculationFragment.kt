package com.example.lab_3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.calculatorapp.R
import com.google.android.material.textfield.TextInputEditText

class CalculationFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_calculation, container, false)

        val etNumber1 = view.findViewById<TextInputEditText>(R.id.et_number1)
        val etNumber2 = view.findViewById<TextInputEditText>(R.id.et_number2)
        val btnAdd = view.findViewById<Button>(R.id.btn_add)
        val btnSubtract = view.findViewById<Button>(R.id.btn_subtract)
        val btnMultiply = view.findViewById<Button>(R.id.btn_multiply)
        val btnDivide = view.findViewById<Button>(R.id.btn_divide)

        // Helper to perform calculation and navigate
        fun performOperation(operation: (Double, Double) -> Double) {
            val num1Str = etNumber1.text.toString()
            val num2Str = etNumber2.text.toString()
            if (num1Str.isEmpty() || num2Str.isEmpty()) {
                Toast.makeText(context, "Please enter both numbers", Toast.LENGTH_SHORT).show()
                return
            }
            val num1 = num1Str.toDouble()
            val num2 = num2Str.toDouble()
            if (operation == ::divide && num2 == 0.0) {
                Toast.makeText(context, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                return
            }
            val result = operation(num1, num2)

            // Navigate to ResultFragment with result
            val resultFragment = ResultFragment.newInstance(result)
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }

        btnAdd.setOnClickListener { performOperation { a, b -> a + b } }
        btnSubtract.setOnClickListener { performOperation { a, b -> a - b } }
        btnMultiply.setOnClickListener { performOperation { a, b -> a * b } }
        btnDivide.setOnClickListener { performOperation(::divide) }

        return view
    }

    private fun divide(a: Double, b: Double): Double = a / b
}