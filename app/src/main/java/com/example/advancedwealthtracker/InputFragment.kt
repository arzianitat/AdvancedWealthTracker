package com.example.advancedwealthtracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText

class InputFragment : Fragment(R.layout.fragment_input) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val incomeEt = view.findViewById<EditText>(R.id.ta_ni_et_income)
        val expensesEt = view.findViewById<EditText>(R.id.ta_ni_et_expenses)
        val btn = view.findViewById<Button>(R.id.ta_ni_btn_save)

        btn.setOnClickListener {

            if (incomeEt.text.isEmpty()) {
                incomeEt.error = "Enter income"
                return@setOnClickListener
            }

            if (expensesEt.text.isEmpty()) {
                expensesEt.error = "Enter expenses"
                return@setOnClickListener
            }

            val bundle = Bundle()
            bundle.putDouble("income", incomeEt.text.toString().toDouble())
            bundle.putDouble("expenses", expensesEt.text.toString().toDouble())

            parentFragmentManager.setFragmentResult("financeKey", bundle)
        }
    }
}