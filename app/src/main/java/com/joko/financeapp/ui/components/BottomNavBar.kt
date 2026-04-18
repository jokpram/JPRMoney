package com.joko.financeapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PieChart
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.joko.financeapp.ui.navigation.Screen

@Composable
fun BottomNavBar(
    screens: List<Screen>,
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = 8.dp,
        windowInsets = NavigationBarDefaults.windowInsets
    ) {
        screens.forEach { screen ->
            val isSelected = currentRoute == screen.route

            val selectedIcon: ImageVector = when (screen) {
                is Screen.Home -> Icons.Filled.Home
                is Screen.Statistics -> Icons.Filled.PieChart
                is Screen.Categories -> Icons.Filled.Category
                is Screen.Settings -> Icons.Filled.Settings
                else -> Icons.Filled.Home
            }

            val unselectedIcon: ImageVector = when (screen) {
                is Screen.Home -> Icons.Outlined.Home
                is Screen.Statistics -> Icons.Outlined.PieChart
                is Screen.Categories -> Icons.Outlined.Category
                is Screen.Settings -> Icons.Outlined.Settings
                else -> Icons.Outlined.Home
            }

            val label = when (screen) {
                is Screen.Home -> "Beranda"
                is Screen.Statistics -> "Statistik"
                is Screen.Categories -> "Kategori"
                is Screen.Settings -> "Pengaturan"
                else -> ""
            }

            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(screen.route) },
                icon = {
                    Icon(
                        if (isSelected) selectedIcon else unselectedIcon,
                        contentDescription = label
                    )
                },
                label = {
                    Text(
                        label,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                )
            )
        }
    }
}