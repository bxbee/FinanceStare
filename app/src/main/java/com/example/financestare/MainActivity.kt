package com.example.financestare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.financestare.data.local.AppDatabase
import com.example.financestare.data.repository.FinanceRepository
import com.example.financestare.ui.navigation.AppNavGraph
import com.example.financestare.ui.theme.FinanceStareTheme
import com.example.financestare.viewmodel.FinanceViewModel
import com.example.financestare.viewmodel.FinanceViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(this)
        val repository = FinanceRepository(database.watchlistDao())
        val viewModelFactory = FinanceViewModelFactory(repository)
        val viewModel: FinanceViewModel = ViewModelProvider(this, viewModelFactory)[FinanceViewModel::class.java]

        enableEdgeToEdge()
        setContent {
            FinanceStareTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    Box(modifier = Modifier.padding(innerPadding)) {
                        AppNavGraph(navController = navController, viewModel = viewModel)
                    }
                }
            }
        }
    }
}