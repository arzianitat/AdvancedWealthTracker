package com.example.advancedwealthtracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class AnalyticsFragment : Fragment(R.layout.fragment_analytics) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val resultTv = view.findViewById<TextView>(R.id.ta_ni_tv_result)

        parentFragmentManager.setFragmentResultListener("financeKey", this) { _, bundle ->

            val income = bundle.getDouble("income")
            val expenses = bundle.getDouble("expenses")

            val manager = WealthManager()
            val result = manager.calculateSavings(income, expenses)

            resultTv.text = "Final Savings: $result"
        }
    }
}