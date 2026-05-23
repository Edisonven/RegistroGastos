package com.example.registrogastos.ViweModels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.registrogastos.Models.Expense
import com.example.registrogastos.Models.ExpenseRepository
import kotlinx.coroutines.launch

class ExpenseViewModel(
    private val repository: ExpenseRepository
) : ViewModel() {

    // Lista obtenida desde Room
    val expenses = repository.expenses

    // Guardar gasto en SQLite
    fun addExpense(
        expenseType: String,
        meterValue: String,
        dateValue: String
    ) {

        viewModelScope.launch {

            val newExpense = Expense(
                expenseType = expenseType,
                meterValue = meterValue,
                date = dateValue
            )

            repository.insertExpense(newExpense)
        }
    }
}