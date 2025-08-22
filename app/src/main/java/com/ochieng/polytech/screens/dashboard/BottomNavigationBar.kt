package com.ochieng.polytech.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ochieng.polytech.R

@Composable
fun BottomNavigationBar(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomNavItem(R.drawable.dashboard, "Dashboard") { navController.navigate("dashboard") }
        BottomNavItem(R.drawable.transact, "Transact") { navController.navigate("transact") }
        BottomNavItem(R.drawable.loan, "Loans") { navController.navigate("loans") }
        BottomNavItem(R.drawable.person, "Profile") { navController.navigate("profile") }
    }
}


@Composable
fun BottomNavItem(iconRes: Int, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            modifier = Modifier.size(36.dp),
            colorFilter = ColorFilter.tint(Color(0xFF1E3A8A))
        )
        Text(
            text = label,
            fontSize = 15.sp,
            color = Color.Black,
            fontWeight = FontWeight.SemiBold
        )
    }
}
