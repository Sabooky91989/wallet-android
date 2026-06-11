package com.example.wallet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.wallet.navigation.NavigationGraph
import com.example.wallet.ui.theme.WalletTheme

class MainActivity : ComponentActivity() {

    private val walletViewModel: WalletViewModel by viewModels()  // สร้าง ViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WalletTheme { // ใช้ WalletTheme ครอบ UI ทั้งหมด
                // ส่ง viewModel เข้าไปที่ NavigationGraph
                NavigationGraph(viewModel = walletViewModel)
            }
        }
    }
}
