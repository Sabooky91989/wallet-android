package com.example.wallet.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.wallet.WalletViewModel

@Composable
fun HomeScreen(navController: NavHostController, viewModel: WalletViewModel) {
    var amount by remember { mutableStateOf("") }
    var friend by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("General") }
    var expanded by remember { mutableStateOf(false) }
    var savingGoal by remember { mutableStateOf(1000) }

    val categories = listOf("Food", "Transport", "Shopping", "Bills", "Other")
    val balance by viewModel.balance.collectAsState()
    val transactions by viewModel.transactions.collectAsState()

    val lowBalanceAlert = balance < 100

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Simple Wallet", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = 8.dp,
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Balance: $balance", fontSize = 20.sp, color = Color.Blue)
                if (lowBalanceAlert) {
                    Text(text = "\u26A0 Low Balance!", color = Color.Red)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Enter Amount") },
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = {
                val value = amount.toIntOrNull()
                if (value != null && value > 0) {
                    viewModel.addTransaction(value, category)
                    amount = ""
                }
            }),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Category: ")
            Box {
                Button(onClick = { expanded = true }, colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0A8D48))) { // สีปุ่มเหมือน Add Money
                    Text(text = category, color = Color.White) // สีข้อความเป็นขาว
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    categories.forEach { cat ->
                        DropdownMenuItem(onClick = {
                            category = cat
                            expanded = false
                        }) {
                            Text(text = cat)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    val value = amount.toIntOrNull()
                    if (value != null && value > 0) {
                        viewModel.addTransaction(value, category)
                        amount = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0A8D48)) // สีเดียวกันกับ Add Money
            ) {
                Text("Add Money", color = Color.White) // ข้อความสีขาว
            }

            Button(
                onClick = {
                    val value = amount.toIntOrNull()
                    if (value != null && value > 0) {
                        viewModel.withdrawTransaction(value)
                        amount = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0A8D48)) // สีเดียวกันกับ Add Money
            ) {
                Text("Withdraw", color = Color.White) // ข้อความสีขาว
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Saving Goal: $savingGoal")
        LinearProgressIndicator(
            progress = (balance.toFloat() / savingGoal.toFloat()).coerceIn(0f, 1f),
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
        )
    }
}

