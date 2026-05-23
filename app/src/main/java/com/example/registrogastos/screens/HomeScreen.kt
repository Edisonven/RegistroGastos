package com.example.registrogastos.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.registrogastos.Navigation.AppScreens
import com.example.registrogastos.ViweModels.ExpenseViewModel
import com.example.registrogastos.ui.ExpenseItem

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: ExpenseViewModel
) {

    val expenses by viewModel.expenses.collectAsState(
        initial = emptyList()
    )

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    navController.navigate(
                        AppScreens.ExpensesFormScreen.route
                    )
                }
            ) {

                Text("+")
            }
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            items(expenses) { expense ->

                ExpenseItem(expense)

            }
        }
    }
}