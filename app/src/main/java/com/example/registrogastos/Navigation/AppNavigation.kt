package com.example.registrogastos.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.registrogastos.Models.AppDatabase
import com.example.registrogastos.Models.ExpenseRepository
import com.example.registrogastos.ViweModels.ExpenseViewModel
import com.example.registrogastos.screens.HomeScreen
import com.example.registrogastos.screens.ExpensesFormScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val context = LocalContext.current

    val db = remember {
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "expenses_db"
        ).build()
    }

    val repository = remember {
        ExpenseRepository(db.expenseDao())
    }

    val expenseViewModel: ExpenseViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {

            override fun <T : ViewModel> create(modelClass: Class<T>): T {

                return ExpenseViewModel(repository) as T
            }
        }
    )

    NavHost(
        navController = navController,
        startDestination = AppScreens.HomeScreen.route
    ) {

        composable(route = AppScreens.HomeScreen.route) {
            HomeScreen(navController, expenseViewModel)
        }

        composable(route = AppScreens.ExpensesFormScreen.route) {
            ExpensesFormScreen(navController, expenseViewModel)
        }
    }
}