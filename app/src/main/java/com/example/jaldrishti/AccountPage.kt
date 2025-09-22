package com.example.jaldrishti

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountPage() {
    val white = Color.White
    val blue = Color(0xFF1565C0)
    val divider = Color(0xFFDCE6F7)
    val subtitleBlue = Color(0xFF90CAF9)
    val avatarSize = 80.dp

    val menuItems = listOf(
        AccountMenuItem("My Groundwater Contribution", Icons.Outlined.WaterDrop),
        AccountMenuItem("My Recharge Plan", Icons.Default.TrendingUp),
        AccountMenuItem("Water Saving Summary", Icons.Default.ShowChart),
        AccountMenuItem("Rainfall Alerts", Icons.Default.CloudQueue),
        AccountMenuItem("My Reports", Icons.Default.Description),
        AccountMenuItem("Community Settings", Icons.Default.Groups),
        AccountMenuItem("Help & Support", Icons.Outlined.SupportAgent),
        AccountMenuItem("About JalDrishti", Icons.Outlined.Info),
        AccountMenuItem("Log Out", Icons.Outlined.Logout)
    )

    Scaffold(
        containerColor = white,
        topBar = {
            TopAppBar(
                title = { Text("Profile", color = blue, fontWeight = FontWeight.Bold, fontSize = 22.sp) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = white),
                actions = {
                    IconButton(onClick = { /* Edit profile logic */ }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit Profile", tint = blue)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(white)
                .padding(padding)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(avatarSize)
                            .clip(CircleShape)
                            .background(subtitleBlue)
                    ) {
                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = "User Avatar",
                            tint = blue,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "+91 8950090370sss",
                        color = blue,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            items(menuItems) { item ->
                AccountMenuRow(item, blue)
                Divider(color = divider, thickness = 1.dp)
            }
        }
    }
}

data class AccountMenuItem(val label: String, val icon: ImageVector)

@Composable
fun AccountMenuRow(item: AccountMenuItem, iconColor: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 24.dp)
            .clickable { /* Navigation logic or action */ }
    ) {
        Icon(item.icon, contentDescription = item.label, tint = iconColor, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(18.dp))
        Text(
            item.label,
            fontSize = 16.sp,
            color = iconColor,
            fontWeight = FontWeight.Medium
        )
    }
}
