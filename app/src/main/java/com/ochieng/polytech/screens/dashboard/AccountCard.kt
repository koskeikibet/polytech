package com.ochieng.polytech.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ochieng.polytech.R

@Composable
fun AccountCard(navController: NavController) {

        val isDarkTheme = isSystemInDarkTheme()
        val shape = RoundedCornerShape(12.dp)
        val borderColor = if (isDarkTheme) Color.White.copy(alpha = 0.4f) else Color.Black.copy(alpha = 0.2f)
        val labelColor = Color.White

    Card(
        shape = shape,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(width = 0.6.dp, color = borderColor, shape = shape),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color(0xFF00008B), Color(0xFF00008B))
                    ),
                    shape = shape
                )
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ActionIconButton(navController, "deposit", R.drawable.deposit, "Deposit", labelColor)
                ActionIconButton(navController, "balance", R.drawable.balance, "Balance", labelColor)
                ActionIconButton(navController, "depositToLoans", R.drawable.repay, "Repay Loans", labelColor)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ActionIconButton(navController, "withdraw", R.drawable.transact, "Withdraw", labelColor)
                ActionIconButton(navController, "ministatement", R.drawable.statement, "Statement", labelColor)
                Spacer(modifier = Modifier.width(72.dp)) // Filler for empty spot
            }
        }
    }
}

@Composable
fun ActionIconButton(
    navController: NavController,
    route: String,
    iconRes: Int,
    label: String,
    labelColor: Color
) {
    val isDarkTheme = isSystemInDarkTheme()
    val borderColor = if (isDarkTheme) Color.White else Color.Black

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(72.dp)
            .padding(4.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(48.dp)
                .background(color = MaterialTheme.colorScheme.surface, shape = CircleShape)
                .border(width = 1.dp, color = borderColor, shape = CircleShape)
        ) {
            IconButton(
                onClick = { navController.navigate(route) },
                modifier = Modifier.size(32.dp)
            ) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = label,
                    modifier = Modifier.size(24.dp),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurface)
                )
            }
        }
        Text(
            text = label,
            fontSize = 12.sp,
            color = labelColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
