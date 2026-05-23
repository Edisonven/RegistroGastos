package com.example.registrogastos.Models

class ExpenseRepository(
    private val dao: ExpenseDao
) {

    val expenses = dao.getExpenses()

    suspend fun insertExpense(expense: Expense) {
        dao.insertExpense(expense)
    }
}