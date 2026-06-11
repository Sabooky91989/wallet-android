package com.example.wallet.navigation

import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.AttachMoney // ✅ ใช้ AttachMoney
import androidx.compose.ui.graphics.Color

data class BottomNavItem(val route: String, val label: String, val icon: ImageVector)

@Composable
fun BottomBar(navController: NavController) {
    val items = listOf(
        BottomNavItem("home", "Home", Icons.Default.Home),
        BottomNavItem("transactions", "Transactions", Icons.Default.Send),
        BottomNavItem("transfer", "Transfer", Icons.Default.AttachMoney),
        BottomNavItem("settings", "Settings", Icons.Default.Settings)
    )
    val navBackStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = navBackStackEntry?.destination?.route

    BottomNavigation(
        backgroundColor = Color(0xFF0A8D48), // สีพื้นหลังของ Navigation
        contentColor = Color.White // สีของไอคอนและข้อความ
    ) {
        items.forEach { item ->
            BottomNavigationItem(
                selected = currentRoute == item.route,
                onClick = { navController.navigate(item.route) },
                label = { Text(item.label) },
                icon = { Icon(imageVector = item.icon, contentDescription = item.label) },
                selectedContentColor = Color.White, // สีของไอคอนเมื่อเลือก
                unselectedContentColor = Color(0xFF81C784) // สีของไอคอนเมื่อไม่ได้เลือก
            )
        }
    }
}

