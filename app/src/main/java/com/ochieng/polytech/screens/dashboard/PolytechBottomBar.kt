package com.ochieng.polytech.screens.dashboard
import BottomNavItem
import com.ochieng.polytech.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.BottomAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PolytechBottomBar(
    navController: NavController,
    currentDestination: String?
) {
    BottomAppBar(
        containerColor = Color(0xFFFFA726),
        tonalElevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem("Home", R.drawable.home, "dashboard", currentDestination) {
                navController.navigate("dashboard") {
                    launchSingleTop = true
                    restoreState = true
                }
            }
            BottomNavItem("Loans", R.drawable.loan, "loans", currentDestination) {
                navController.navigate("loans") {
                    launchSingleTop = true
                    restoreState = true
                }
            }
            BottomNavItem("Transact", R.drawable.transact, "transact", currentDestination) {
                navController.navigate("transact") {
                    launchSingleTop = true
                    restoreState = true
                }
            }
            BottomNavItem("Profile", R.drawable.person, "profile", currentDestination) {
                navController.navigate("profile") {
                    launchSingleTop = true
                    restoreState = true
                }
            }
        }
    }
}
