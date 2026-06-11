package com.example.wallet

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

@Composable
fun TransferScreen(viewModel: WalletViewModel) {
    var amount by remember { mutableStateOf("") }
    var recipient by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var isSuccess by remember { mutableStateOf<Boolean?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Transfer Money", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = recipient,
            onValueChange = { recipient = it },
            label = { Text("Recipient Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val amt = amount.toIntOrNull()
                if (recipient.isNotBlank() && amt != null && amt > 0) {
                    val success = viewModel.transferMoneyTo(recipient, amt)
                    isSuccess = success
                    message = if (success) {
                        "✅ Transferred $$amt to $recipient"
                    } else {
                        "❌ Transfer failed: Insufficient funds"
                    }
                    amount = ""
                    recipient = ""
                } else {
                    isSuccess = false
                    message = "⚠️ Please enter valid recipient and amount"
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0A8D48)) // สีปุ่มที่ต้องการ
        ) {
            Text("Confirm Transfer", color = Color.White) // ข้อความสีขาว
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (message.isNotEmpty()) {
            Text(
                text = message,
                color = when (isSuccess) {
                    true -> Color(0xFF4CAF50) // Green สำหรับข้อความสำเร็จ
                    false -> Color(0xFFF44336) // Red สำหรับข้อความผิดพลาด
                    else -> MaterialTheme.colors.onSurface
                },
                fontSize = 16.sp
            )
        }
    }
}
