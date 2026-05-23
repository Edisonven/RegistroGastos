package com.example.registrogastos.Navigation

sealed class AppScreens(val route: String) {
    object HomeScreen: AppScreens("home_screen")
    object  ExpensesFormScreen: AppScreens("expenses_form_screen")
}