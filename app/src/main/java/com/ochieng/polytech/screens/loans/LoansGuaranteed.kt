package com.ochieng.polytech.screens.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.ochieng.polytech.models.LoansGuaranteedViewModel
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar
import com.ochieng.polytech.service.PreferenceManager
import com.ochieng.polytech.R
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoansGuaranteed(navController: NavController, viewModel: LoansGuaranteedViewModel = viewModel()) {
    val context = LocalContext.current
    val phoneNumber = remember { mutableStateOf(PreferenceManager.getPhoneNumber() ?: "") }
    val guarantors by viewModel.guaranteedLoans.collectAsState()
    val error by viewModel.error.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var showErrorDialog by remember { mutableStateOf(false) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    LaunchedEffect(phoneNumber.value) {
        if (phoneNumber.value.isNotEmpty()) {
            viewModel.fetchGuaranteedLoans(phoneNumber.value)
        }
    }

    LaunchedEffect(error) {
        if (!error.isNullOrEmpty()) {
            showErrorDialog = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Loans Guaranteed", fontWeight = FontWeight.Bold)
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
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFFFA726)
                    ),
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
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                when {
                    isLoading -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = Color.Blue)
                        }
                    }

                    guarantors != null -> {
                        if (guarantors!!.isEmpty()) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("You have not guaranteed any loans.", fontSize = 18.sp)
                            }
                        } else {
                            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                                Text("Guarantors", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(10.dp))
                                guarantors!!.forEach {
                                    Text(text = "${it.name} - KES ${it.amount}")
                                    Spacer(modifier = Modifier.height(6.dp))
                                }
                            }
                        }
                    }
                }

                if (showErrorDialog && error != null) {
                    AlertDialog(
                        onDismissRequest = {
                            showErrorDialog = false
                            navController.navigate("dashboard") {
                                popUpTo("loansGuaranteed") { inclusive = true }
                            }
                        },
                        confirmButton = {
                            TextButton(onClick = {
                                showErrorDialog = false
                                navController.navigate("dashboard") {
                                    popUpTo("loansGuaranteed") { inclusive = true }
                                }
                            }) {
                                Text("OK", fontWeight = FontWeight.Bold, color = Color(0xFFEF6C00))
                            }
                        },
                        title = {
                            Text("Oops!", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        },
                        text = {
                            Text(
                                error ?: "An unknown error occurred.",
                                fontSize = 16.sp,
                                textAlign = TextAlign.Start,
                                lineHeight = 22.sp
                            )
                        },
                        containerColor = Color.White,
                        titleContentColor = Color(0xFFD84315),
                        textContentColor = Color.Black,
                        shape = MaterialTheme.shapes.large
                    )
                }
            }
        }
    }
}
