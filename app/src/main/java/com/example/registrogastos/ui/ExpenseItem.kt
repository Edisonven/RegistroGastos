package com.example.registrogastos.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Receipt
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.registrogastos.Models.Expense

@Composable
fun ExpenseItem(expense: Expense) {

    val icon = when (expense.expenseType.lowercase()) {
        "agua" -> Icons.Outlined.WaterDrop
        "luz" -> Icons.Outlined.ElectricBolt
        "gas" -> Icons.Outlined.LocalFireDepartment
        else -> Icons.Outlined.Receipt
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {

            Icon(
                imageVector = icon,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = expense.expenseType)
        }

        Text(text = "$${expense.meterValue}")
        Text(text = expense.date)
    }
}