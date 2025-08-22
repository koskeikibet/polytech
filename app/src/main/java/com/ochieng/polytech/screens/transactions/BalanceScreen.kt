package com.ochieng.polytech.screens.transactions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.ochieng.polytech.R
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.service.PreferenceManager
import com.ochieng.polytech.models.BalanceViewModel
import com.ochieng.polytech.screens.dashboard.BalanceCard
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BalanceScreen(navController: NavController, viewModel: BalanceViewModel = viewModel()) {
    val balances by viewModel.balances.collectAsState()
    val error by viewModel.error.collectAsState()
    val phoneNumber = PreferenceManager.getPhoneNumber() ?: ""

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    var showErrorDialog by remember { mutableStateOf(false) }

    LaunchedEffect(phoneNumber) {
        if (phoneNumber.isNotEmpty()) {
            viewModel.fetchBalances(phoneNumber)
        }
    }

    if (error != null) {
        showErrorDialog = true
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
                        Text("Balances", fontWeight = FontWeight.Bold)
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
        }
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
                .padding(16.dp)
        ) {
            when {
                balances != null -> {
                    LazyColumn {
                        items(balances!!) { balance ->
                            BalanceCard(balance)
                        }
                    }
                }

                error != null -> {
                    // Handled in dialog
                }

                else -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.Blue)
                    }
                }
            }

            if (showErrorDialog && error != null) {
                AlertDialog(
                    onDismissRequest = { showErrorDialog = false },
                    confirmButton = {
                        TextButton(onClick = {
                            showErrorDialog = false
                            navController.popBackStack()
                        }) {
                            Text("OK", color = Color(0xFFEF6C00), fontWeight = FontWeight.Bold)
                        }
                    },
                    title = { Text("Error", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
                    text = { Text(error ?: "", fontSize = 16.sp) },
                    containerColor = Color.White,
                    titleContentColor = Color(0xFFD84315),
                    textContentColor = Color.Black
                )
            }
        }
    }
}
