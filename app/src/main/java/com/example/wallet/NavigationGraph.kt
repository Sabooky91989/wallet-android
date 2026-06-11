package com.example.wallet.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.wallet.WalletViewModel
import com.example.wallet.screens.*
import com.example.wallet.TransactionsScreen
import com.example.wallet.TransferScreen
import com.example.wallet.SettingsScreen

// ✅ ฟังก์ชันนี้ต้องรับ viewModel จากภายนอก (จาก MainActivity)
@Composable
fun NavigationGraph(viewModel: WalletViewModel) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(navController, viewModel)  // ส่ง viewModel เข้าไปที่ HomeScreen
            }
            composable("transactions") {
                TransactionsScreen(viewModel = viewModel)
            }
            composable("transfer") {
                TransferScreen(viewModel = viewModel)
            }
            composable("settings") {
                SettingsScreen(viewModel = viewModel)  // ส่ง viewModel ไปที่ SettingsScreen
            }
        }
    }
}


