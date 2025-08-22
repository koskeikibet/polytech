package com.ochieng.polytech.screens.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.models.LoanBalanceViewModel
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar
import com.ochieng.polytech.service.PreferenceManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoanBalanceScreen(
    navController: NavController,
    viewModel: LoanBalanceViewModel = viewModel()
) {
    val phoneNumber = remember { PreferenceManager.getPhoneNumber() ?: "" }
    val balanceResponseState = viewModel.balanceResponse.collectAsState()
    val isLoading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    LaunchedEffect(phoneNumber) {
        viewModel.fetchLoanBalance(phoneNumber)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Loan Balances", fontWeight = FontWeight.Bold)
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

                balanceResponseState.value != null -> {
                    val response = balanceResponseState.value!!
                    val loanBalances = response.LoanBalances

                    Card(
                        modifier = Modifier
                            .padding(top = 32.dp, start = 24.dp, end = 24.dp)
                            .fillMaxWidth()
                            .fillMaxHeight(0.75f),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(24.dp)
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState()),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Loan Balance Summary",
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

                            loanBalances.forEach { loan ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("Loan Number:", modifier = Modifier.alpha(alpha = 0.7f))
                                    Text(
                                        loan.LoanNo ?: "N/A",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text("Product Type:", modifier = Modifier.alpha(alpha = 0.7f))
                                    Text(
                                        loan.ProductType ?: "N/A",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text("Balance:", modifier = Modifier.alpha(alpha = 0.7f))
                                    Text(
                                        "KES ${loan.BalanceAmount}",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = Color(0xFF00796B)
                                    )

                                    Divider(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 16.dp),
                                        thickness = 1.dp,
                                        color = Color.LightGray
                                    )
                                }
                            }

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
                }

                error != null -> {
                    AlertDialog(
                        onDismissRequest = { },
                        title = {
                            Text(
                                text = "Something Went Wrong",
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
                                viewModel.clearError()
                                navController.navigate("dashboard") {
                                    popUpTo("loanbalancescreen") { inclusive = true }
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
