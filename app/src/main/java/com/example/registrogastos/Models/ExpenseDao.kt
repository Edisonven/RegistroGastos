package com.example.registrogastos.Models

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    @Query("SELECT * FROM expenses")
    fun getExpenses(): Flow<List<Expense>>

    @Insert
    suspend fun insertExpense(expense: Expense): Long
}