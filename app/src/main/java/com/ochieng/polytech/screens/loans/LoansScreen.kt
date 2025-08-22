package com.ochieng.polytech.screens.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.R
import com.ochieng.polytech.dataClasses.LoanApplicationRequest
import com.ochieng.polytech.models.LoanApplicationViewModel
import com.ochieng.polytech.models.LoanLimitViewModel
import com.ochieng.polytech.models.TransactionalAccountViewModel
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar
import com.ochieng.polytech.service.PreferenceManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoansScreen(
    navController: NavController,
    viewModel: LoanLimitViewModel = viewModel(),
    accountViewModel: TransactionalAccountViewModel = viewModel(),
    loanAppViewModel: LoanApplicationViewModel = viewModel()
) {
    val context = LocalContext.current
    val phoneNumber = remember { PreferenceManager.getPhoneNumber() ?: "" }

    val loanLimit by viewModel.loanLimit.collectAsState()
    val isLoading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    val accounts by accountViewModel.accounts.collectAsState()
    val appResponse by loanAppViewModel.loanResponse.collectAsState()
    val appError by loanAppViewModel.error.collectAsState()

    var showLoanForm by remember { mutableStateOf(false) }
    var amount by remember { mutableStateOf("") }
    var period by remember { mutableStateOf("") }
    var narration by remember { mutableStateOf("") }

    val selectedAccount = accounts.firstOrNull()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    LaunchedEffect(phoneNumber) {
        accountViewModel.getAccounts(phoneNumber)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text( text = "Loans", color = Color.Black, fontWeight = FontWeight.Bold)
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
                )
            )
        },
        bottomBar = {
            PolytechBottomBar(
                navController = navController,
                currentDestination = currentDestination
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
                    )
                )
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                LoanActionIcon(title = "Loan Limit", icon = R.drawable.limit) {
                    navController.navigate("check_loan_limit")
                }

                LoanActionIcon(title = "Loan Balance", icon = R.drawable.loan_balance) {
                    navController.navigate("loan_balance")
                }

                LoanActionIcon(title = "Apply Loan", icon = R.drawable.apply) {
                    navController.navigate("apply_loan")
                }

                LoanActionIcon(title = "RepayLoan", icon = R.drawable.repay) {
                    navController.navigate("depositToLoans")
                }

            }

            Spacer(modifier = Modifier.height(24.dp))

            when {
                isLoading -> CircularProgressIndicator()
                loanLimit != null -> {
                    Text("Limit: KES ${loanLimit!!.LimitAmount}", fontWeight = FontWeight.Bold)
                    Text(loanLimit!!.Message)
                }
                error != null -> Text("Error: $error", color = Color.Red)
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (showLoanForm) {
                Text("Apply for Loan", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = period,
                    onValueChange = { period = it },
                    label = { Text("Repayment Period (months)") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = narration,
                    onValueChange = { narration = it },
                    label = { Text("Narration") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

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
                    }
                ) {
                    Text("APPLY", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(16.dp))

                when {
                    appResponse != null -> {
                        Text("Application Status: ${appResponse!!.StatusDescription}")
                        Text("Document No: ${appResponse!!.DocumentNo}")
                    }
                    appError != null -> Text("Error: $appError", color = Color.Red)
                }
            }
        }
    }
}
@Composable
fun LoanActionIcon(title: String, icon: Int, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Card(
            modifier = Modifier
                .size(72.dp)
                .padding(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            onClick = onClick
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Icon(
                    painter = painterResource(id = icon),
                    contentDescription = title,
                    tint = Color.Black,
                    modifier = Modifier.size(36.dp)
                )
            }
        }
        Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
    }
}
