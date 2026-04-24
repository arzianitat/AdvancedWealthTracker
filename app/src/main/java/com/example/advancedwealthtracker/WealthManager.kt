package com.example.advancedwealthtracker

class WealthManager {

    fun calculateSavings(income: Double, expenses: Double): Double {
        val k = 0.5
        return (income - expenses) * k
    }
}