package com.ochieng.polytech.screens.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.models.GuarantorViewModel
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar
import com.ochieng.polytech.screens.transactions.getPhoneNumberFromPrefs
import com.ochieng.polytech.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuarantorScreen(navController: NavController, viewModel: GuarantorViewModel = viewModel()) {
    val context = LocalContext.current
    val phoneNumber = remember { mutableStateOf(getPhoneNumberFromPrefs(context) ?: "") }
    val guarantors = viewModel.guarantors.value
    val error = viewModel.error.value
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route
    val showEmptyDialog = remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        if (phoneNumber.value.isNotEmpty()) {
            viewModel.fetchGuarantors(phoneNumber.value)
        }
    }

    LaunchedEffect(guarantors) {
        if (guarantors != null && guarantors.isEmpty()) {
            showEmptyDialog.value = true
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Guarantors", fontWeight = FontWeight.Bold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.back1),
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFAB40)),
                modifier = Modifier.height(100.dp)
            )
        },
        bottomBar = {
            PolytechBottomBar(
                navController = navController,
                currentDestination = currentDestination
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
                    )
                )
                .padding(innerPadding)
                .padding(16.dp),
            contentAlignment = Alignment.TopStart
        ) {
            when {
                guarantors != null -> {
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        guarantors.forEach { guarantor ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = guarantor.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = Color(0xFF6A1B9A)
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "KES ${guarantor.amount}",
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }

                error != null -> {
                    AlertDialog(
                        onDismissRequest = { /* Do nothing to force user to acknowledge */ },
                        title = { Text("Server Error") },
                        text = {
                            Text(
                                text = error,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        confirmButton = {
                            TextButton(onClick = {
                                viewModel.error.value = null
                                navController.navigate("dashboard") {
                                    popUpTo("guarantorscreen") { inclusive = true }
                                }
                            }) {
                                Text("OK")
                            }
                        }
                    )
                }

                else -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color.Blue)
                    }
                }
            }
        }

        if (showEmptyDialog.value) {
            AlertDialog(
                onDismissRequest = {  },
                confirmButton = {
                    TextButton(onClick = {
                        showEmptyDialog.value = false
                        navController.navigate("dashboard") {
                            popUpTo("guarantorscreen") { inclusive = true }
                        }
                    }) {
                        Text("OK")
                    }
                },
                title = { Text("No Guarantors") },
                text = { Text("You have no Guarantors.") }
            )
        }
    }
}
