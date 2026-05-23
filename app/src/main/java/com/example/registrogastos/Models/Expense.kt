package com.example.registrogastos.Models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val expenseType: String,
    val meterValue: String,
    val date: String
)