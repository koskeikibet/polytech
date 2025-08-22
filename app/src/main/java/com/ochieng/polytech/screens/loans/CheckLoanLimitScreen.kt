package com.ochieng.polytech.screens.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.models.LoanLimitViewModel
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar
import com.ochieng.polytech.service.PreferenceManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckLoanLimitScreen(
    navController: NavController,
    viewModel: LoanLimitViewModel = viewModel()
) {
    val phoneNumber = remember { PreferenceManager.getPhoneNumber() ?: "" }
    val loanLimit by viewModel.loanLimit.collectAsState()
    val isLoading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    LaunchedEffect(phoneNumber) {
        viewModel.checkLoanLimit(phoneNumber)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Loan Limit", fontWeight = FontWeight.Bold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFFA726)
                )
            )
        },
        bottomBar = {
            PolytechBottomBar(
                navController = navController,
                currentDestination = currentDestination
            )
        },

        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets(0.dp)
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
                    )
                ),
            contentAlignment = Alignment.TopCenter
        ) {
            when {
                isLoading -> CircularProgressIndicator(modifier = Modifier.padding(top = 32.dp))

                loanLimit != null -> Card(
                    modifier = Modifier
                        .padding(top = 32.dp, start = 24.dp, end = 24.dp)
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(24.dp)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Loan Limit Details",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = Color(0xFF0288D1),
                                fontWeight = FontWeight.Bold
                            )
                        )

                        Divider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            thickness = 1.dp,
                            color = Color.LightGray
                        )

                        Text("Phone Number:", fontWeight = FontWeight.SemiBold)
                        Text(phoneNumber, fontWeight = FontWeight.Bold, fontSize = 18.sp)

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Loan Limit:", fontWeight = FontWeight.SemiBold)
                        Text(
                            "KES ${loanLimit!!.LimitAmount}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(loanLimit!!.Message, fontSize = 16.sp)

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = { navController.popBackStack() },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text("Close", color = Color.White)
                        }
                    }
                }

                error != null -> {
                    AlertDialog(
                        onDismissRequest = { /* prevent dismiss without user action */ },
                        title = {
                            Text(
                                text = "Oops! Something Went Wrong",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = Color(0xFFD32F2F)
                            )
                        },
                        text = {
                            Text(
                                text = error ?: "An unknown error occurred. Please try again later.",
                                fontSize = 16.sp
                            )
                        },
                        confirmButton = {
                            TextButton(onClick = {
                                viewModel.clearError() // Clear error after user acknowledges it
                                navController.navigate("dashboard") {
                                    popUpTo("loanlimitscreen") { inclusive = true }
                                }
                            }) {
                                Text("OK")
                            }
                        },
                        containerColor = Color.White,
                        tonalElevation = 8.dp,
                        shape = MaterialTheme.shapes.large
                    )
                }
            }
        }
    }
}
