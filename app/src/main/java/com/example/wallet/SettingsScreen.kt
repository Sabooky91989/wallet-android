package com.example.wallet

import android.os.Bundle
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material.icons.Icons // สำหรับ Icons
import androidx.compose.material.icons.filled.* // หรือสามารถเลือกไอคอนที่คุณต้องการ
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment // สำหรับการจัดตำแหน่ง
import androidx.compose.ui.graphics.Color


@Composable
fun SettingsScreen(viewModel: WalletViewModel) {
    var isDarkMode by remember { mutableStateOf(false) }
    var selectedLanguage by remember { mutableStateOf("English") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Settings", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        // Theme Switcher
        Text(text = "Theme", fontSize = 18.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Dark Mode")
            Switch(
                checked = isDarkMode,
                onCheckedChange = { isDarkMode = it }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Language Selection
        Text(text = "Language", fontSize = 18.sp)

        var expanded by remember { mutableStateOf(false) }

        Box {
            Button(
                onClick = { expanded = true },
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0A8D48)) // สีเขียว
            ) {
                Text(selectedLanguage, color = Color.White) // ข้อความสีขาว
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(onClick = {
                    selectedLanguage = "English"
                    expanded = false
                }) {
                    Text("English")
                }
                DropdownMenuItem(onClick = {
                    selectedLanguage = "Thai"
                    expanded = false
                }) {
                    Text("Thai")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Security Settings (Password Visibility Toggle)
        Text(text = "Security", fontSize = 18.sp)
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = "Toggle password visibility"
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // About App (App Version Info)
        Text(text = "About App", fontSize = 18.sp)
        Text(text = "App Version: 1.0.0", fontSize = 14.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { /* Handle Save Changes */ },
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF0A8D48)) // ใช้สีเขียวสำหรับปุ่ม
        ) {
            Text("Save Changes", color = Color.White) // ข้อความปุ่มเป็นสีขาว
        }
    }
}

