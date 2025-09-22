package com.example.lab_3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.calculatorapp.R

class ResultFragment : Fragment() {

    companion object {
        private const val ARG_RESULT = "result"

        fun newInstance(result: Double): ResultFragment {
            val fragment = ResultFragment()
            val args = Bundle()
            args.putDouble(ARG_RESULT, result)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_result, container, false)

        val tvAnswer = view.findViewById<TextView>(R.id.tv_answer)
        val btnBack = view.findViewById<Button>(R.id.btn_back)

        val result = arguments?.getDouble(ARG_RESULT) ?: 0.0
        tvAnswer.text = "Answer: $result"

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()  // Go back to CalculationFragment
        }

        return view
    }
}