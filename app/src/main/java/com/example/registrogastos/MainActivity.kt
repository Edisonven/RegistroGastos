package com.example.registrogastos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.registrogastos.Models.AppDatabase
import com.example.registrogastos.Navigation.AppNavigation


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "expenses_db"
        ).build()

        enableEdgeToEdge()
        setContent{
            AppNavigation()
        }
    }
}

