package com.ochieng.polytech.screens.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.dataClasses.LoanApplicationRequest
import com.ochieng.polytech.models.LoanApplicationViewModel
import com.ochieng.polytech.models.TransactionalAccountViewModel
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar
import com.ochieng.polytech.service.PreferenceManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplyLoanScreen(
    navController: NavController,
    loanAppViewModel: LoanApplicationViewModel = viewModel(),
    accountViewModel: TransactionalAccountViewModel = viewModel()
) {

    val phoneNumber = remember { PreferenceManager.getPhoneNumber() ?: "" }

    val accounts by accountViewModel.accounts.collectAsState()
    val appResponse by loanAppViewModel.loanResponse.collectAsState()
    val appError by loanAppViewModel.error.collectAsState()

    var amount by remember { mutableStateOf("") }
    var period by remember { mutableStateOf("") }
    var narration by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("") }
    var dialogMessage by remember { mutableStateOf("") }

    val selectedAccount = accounts.firstOrNull()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    LaunchedEffect(phoneNumber) {
        accountViewModel.getAccounts(phoneNumber)
    }

    Scaffold(
        topBar = {  Ken@2025
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Loan Application", fontWeight = FontWeight.Bold)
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
                .consumeWindowInsets(innerPadding)
                .padding(innerPadding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
                    )
                )
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Apply for a Loan",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))

                val textFieldModifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)

                val fieldColors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White,
                    unfocusedTextColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedBorderColor = Color.Gray,
                    focusedBorderColor = Color.Black,
                    cursorColor = Color.Black
                )

                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it.filter { char -> char.isDigit() } },
                    placeholder = { Text("Enter Amount", color = Color.Gray) },
                    modifier = textFieldModifier,
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 14.sp),
                    colors = fieldColors,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = period,
                    onValueChange = { period = it.filter { char -> char.isDigit() } },
                    placeholder = { Text("Repayment Period (months)", color = Color.Gray) },
                    modifier = textFieldModifier,
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    textStyle = TextStyle(fontSize = 14.sp),
                    colors = fieldColors,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = narration,
                    onValueChange = { narration = it },
                    placeholder = { Text("Loan Description", color = Color.Gray) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp), // Taller for multiline
                    shape = RoundedCornerShape(8.dp),
                    singleLine = false,
                    maxLines = 3,
                    textStyle = TextStyle(fontSize = 14.sp),
                    colors = fieldColors
                )

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        selectedAccount?.let {
                            loanAppViewModel.applyForLoan(
                                LoanApplicationRequest(
                                    PhoneNumber = phoneNumber,
                                    AccountNo = it.AccountNo,
                                    AmountApplied = amount.toIntOrNull() ?: 0,
                                    RepaymentPeriod = period.toIntOrNull() ?: 0,
                                    Narration = narration
                                )
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("APPLY", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))

                LaunchedEffect(appResponse, appError) {
                    if (appResponse != null) {
                        dialogTitle = ""
                        dialogMessage =
                            appResponse!!.StatusDescription
                        showDialog = true
                    } else if (appError != null) {
                        dialogTitle = "Error"
                        dialogMessage = appError ?: "An unknown error occurred"
                        showDialog = true
                    }
                }

                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text(dialogTitle, fontWeight = FontWeight.Bold) },
                        text = { Text(dialogMessage) },
                        confirmButton = {
                            Button(onClick = {
                                showDialog = false
                                loanAppViewModel.clearMessages()
                            }) {
                                Text("OK")
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        containerColor = Color.White
                    )
                }
            }
        }
    }
}
