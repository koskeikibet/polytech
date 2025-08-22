import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.R
import com.ochieng.polytech.screens.dashboard.AccountCard
import com.ochieng.polytech.screens.dashboard.PromotionsBanner
import com.ochieng.polytech.screens.dashboard.QuickActions
import com.ochieng.polytech.service.PreferenceManager

@Composable
fun getGreetingMessage(userName: String): String {
    val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
    val greeting = when (hour) {
        in 5..11 -> "Good morning"
        in 12..16 -> "Good afternoon"
        else -> "Good evening"
    }
    return "$greeting, $userName"
}

@SuppressLint("UnusedBoxWithConstraintsScope", "UnrememberedMutableInteractionSource")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Dashboard(navController: NavController) {
    val gradientBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
    )

    val userName = PreferenceManager.getUserName()
    val greetingMessage = getGreetingMessage(userName.toString())

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    Scaffold(
        modifier = Modifier,
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = greetingMessage,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                    )
                },
                actions = {
                    IconButton(
                        onClick = { navController.navigate("profile") },
                        modifier = Modifier.size(56.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.person),
                            contentDescription = "Profile",
                            modifier = Modifier.size(42.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFFAB40),
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    actionIconContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        bottomBar = {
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
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(gradientBrush)
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            AccountCard(navController)
            Spacer(modifier = Modifier.height(16.dp))
            QuickActions(navController)
            Spacer(modifier = Modifier.height(16.dp))
            PromotionsBanner()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun BottomNavItem(
    label: String,
    iconResId: Int,
    route: String,
    currentDestination: String?,
    onClick: () -> Unit
) {
    val selected = currentDestination == route
    val defaultColor = Color.Black
    val activeColor = Color.DarkGray
    val contentColor = if (selected) activeColor else defaultColor

    Box(
        modifier = Modifier
            .height(72.dp)
            .clickable(
                onClick = onClick,
                interactionSource = MutableInteractionSource(),
                indication = null
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                painter = painterResource(id = iconResId),
                contentDescription = label,
                tint = contentColor,
                modifier = Modifier.size(28.dp)
            )
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = contentColor
            )
        }
    }
}
