package com.example.jaldrishti

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class MenuCard(
    val text: String,
    val iconRes: Int,
    val bgColor: Color,
    val iconTint: Color = Color.White,
    val textSize: TextUnit = 18.sp
)

data class BottomNavItem(val route: String, val iconRes: Int, val label: String)

@Composable
fun AppMainScreen() {
    var currentPage by remember { mutableStateOf("home") }
    val accent = Color(0xFF52CCC4)
    val navBg = Color(0xFFF4F9FB)

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentPage,
                onItemSelected = { selectedRoute ->
                    if (currentPage != selectedRoute) {
                        currentPage = selectedRoute
                    }
                },
                backgroundColor = navBg,
                accentColor = accent
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentPage) {
                "home" -> JalDrishtiHomeScreen()
                "dashboard" -> DashboardPage("Dashboard", accent)
                "news" -> NewsPage("News", accent)
                "account" -> AccountPage()
                else -> JalDrishtiHomeScreen()
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    onItemSelected: (String) -> Unit,
    backgroundColor: Color,
    accentColor: Color,
) {
    val items = listOf(
        BottomNavItem("home", R.drawable.baseline_home_24, "Home"),
        BottomNavItem("dashboard", R.drawable.baseline_dashboard_24, "Dashboard"),
        BottomNavItem("news", R.drawable.baseline_newspaper_24, "News"),
        BottomNavItem("account", R.drawable.baseline_account_circle_24, "Account")
    )
    NavigationBar(
        containerColor = backgroundColor,
        tonalElevation = 2.dp
    ) {
        items.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(item.iconRes),
                        contentDescription = item.label,
                        tint = if (item.route == currentRoute) accentColor else Color.Gray
                    )
                },
                label = {
                    Text(
                        item.label,
                        fontWeight = if (item.route == currentRoute) FontWeight.Bold else FontWeight.Normal,
                        color = if (item.route == currentRoute) accentColor else Color.DarkGray,
                        fontSize = 12.sp  // smaller, balanced font size for bottom nav label
                    )
                },
                selected = item.route == currentRoute,
                onClick = { onItemSelected(item.route) }
            )
        }
    }
}

@Composable
fun JalDrishtiHomeScreen() {
    val accent = Color(0xFF52CCC4)
    val darkText = Color(0xFF1A3149)
    val cardItems = listOf(
        MenuCard("Feasibility", R.drawable.baseline_dashboard_24, Color(0xFF52CCC4)),
        MenuCard("Local Rainfall", R.drawable.baseline_dashboard_24, Color(0xFF8CE2D0)),
        MenuCard("        AR\nMeasurement", R.drawable.baseline_dashboard_24, Color(0xFF73C6EB)),
        MenuCard("Maintenance", R.drawable.maintain, Color(0xFF3D6BAA)),
        MenuCard("Installer", R.drawable.baseline_dashboard_24, Color(0xFF30B6C0)),
        MenuCard("Awareness", R.drawable.baseline_dashboard_24, Color(0xFF314786))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp)
    ) {
        Spacer(modifier = Modifier.height(28.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.width(14.dp))
            Column {
                Text(
                    "JalDrishti",
                    color = accent,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 34.sp,
                    letterSpacing = 1.5.sp
                )
                Text(
                    "Harvest Every Drop, Securely",
                    fontSize = 18.sp,
                    color = darkText,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(R.drawable.mhome),
            contentDescription = "Header Illustration",
            modifier = Modifier
                .size(280.dp)
                .align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Explore Features",
            color = accent,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 14.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 18.dp, top = 6.dp, start = 6.dp, end = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(cardItems) { card ->
                DashboardMenuCard(card)
            }
        }
    }
}

@Composable
fun DashboardMenuCard(card: MenuCard) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = card.bgColor),
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        onClick = {  }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(card.iconRes),
                contentDescription = card.text,
                modifier = Modifier.size(42.dp),
                tint = card.iconTint
            )
            Spacer(Modifier.height(12.dp))
            Text(
                card.text,
                color = Color.White,
                fontSize = card.textSize,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 4.dp),
                softWrap = true
            )
        }
    }
}

