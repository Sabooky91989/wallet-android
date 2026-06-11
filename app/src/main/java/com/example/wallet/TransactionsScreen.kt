package com.example.wallet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wallet.WalletViewModel

@Composable
fun TransactionsScreen(viewModel: WalletViewModel) {
    val transactions by viewModel.transactions.collectAsState()
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Food", "Transport", "Shopping", "Bills", "Other")

    val filteredTransactions = if (selectedCategory == "All") {
        transactions
    } else {
        transactions.filter { it.contains(selectedCategory) }
    }

    val incomeTotal = transactions.filter { it.contains("Added") }
        .sumOf { Regex("\\d+").find(it)?.value?.toIntOrNull() ?: 0 }

    val expenseTotal = transactions.filter { it.contains("Withdrew") || it.contains("Transferred") }
        .sumOf { Regex("\\d+").find(it)?.value?.toIntOrNull() ?: 0 }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Transactions", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Income: +$incomeTotal", color = Color(0xFF4CAF50), fontSize = 16.sp)
            Text("Expenses: -$expenseTotal", color = Color(0xFFF44336), fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Filter: ")
            DropdownMenuFilter(
                selectedCategory = selectedCategory,
                categories = categories,
                onCategorySelected = { selectedCategory = it }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(filteredTransactions) { transaction ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    elevation = 4.dp
                ) {
                    Text(
                        text = transaction,
                        modifier = Modifier.padding(12.dp),
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
fun DropdownMenuFilter(
    selectedCategory: String,
    categories: List<String>,
    onCategorySelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        Button(
            onClick = { expanded = true },
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0xFF4CAF50), // ปรับสีพื้นหลังปุ่มเป็นสีเขียว
                contentColor = Color.White
            ),
            modifier = Modifier.padding(end = 8.dp)
        ) {
            Text(selectedCategory, fontSize = 16.sp)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            categories.forEach { category ->
                DropdownMenuItem(
                    onClick = {
                        onCategorySelected(category)
                        expanded = false
                    },
                    modifier = Modifier.background(
                        if (category == selectedCategory) Color(0xFF4CAF50) else Color.Transparent
                    )
                ) {
                    Text(
                        text = category,
                        color = if (category == selectedCategory) Color.White else Color.Black
                    )
                }
            }
        }
    }
}




