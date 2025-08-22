package com.ochieng.polytech

import Dashboard
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ochieng.polytech.screens.transactions.BalanceScreen
import com.ochieng.polytech.screens.loans.ApplyLoanScreen
import com.ochieng.polytech.screens.loans.CheckLoanLimitScreen
import com.ochieng.polytech.screens.loans.DepositToLoans
import com.ochieng.polytech.screens.loans.GuarantorScreen
import com.ochieng.polytech.screens.loans.LoanBalanceScreen
import com.ochieng.polytech.screens.loans.LoansGuaranteed
import com.ochieng.polytech.screens.loans.LoansScreen
import com.ochieng.polytech.screens.login.ChangePinScreen
import com.ochieng.polytech.screens.login.LoginScreen
import com.ochieng.polytech.screens.login.OtpScreen
import com.ochieng.polytech.screens.login.ManagePinScreen
import com.ochieng.polytech.screens.profile.ProfileScreen
import com.ochieng.polytech.screens.transactions.DepositScreen
import com.ochieng.polytech.screens.transactions.StatementScreen
import com.ochieng.polytech.screens.transactions.TransactScreen
import com.ochieng.polytech.screens.transactions.WithdrawScreen
import com.ochieng.polytech.service.PreferenceManager
import com.ochieng.polytech.ui.theme.PolytechTheme

@Composable
fun PolytechApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onNavigateToDashboard = { navController.navigate("dashboard") },
                onNavigateToChangePin = { navController.navigate("changePin") },
                onNavigateToOtp = { phoneNumber ->
                    navController.navigate("otp/$phoneNumber")
                }
            )
        }

        composable("changePin") {
            ChangePinScreen(
                onNavigateToLogin = {
                    navController.navigate("login") {
                        popUpTo("changePin") { inclusive = true }
                    }
                }
            )
        }

        composable("dashboard") { Dashboard(navController) }
        composable("withdraw") { WithdrawScreen(navController) }
        composable("loans") { LoansScreen(navController) }
        composable("loans_guaranteed") { LoansGuaranteed(navController) }
        composable("deposit") { DepositScreen(navController) }
        composable("depositToLoans") { DepositToLoans(navController) }
        composable("balance") { BalanceScreen(navController) }
        composable("ministatement") { StatementScreen(navController) }

        composable("profile") {
            ProfileScreen(
                navController = navController,
                onSignOut = {
                    PreferenceManager.clear()
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onManagePin = {
                    navController.navigate("managepin")
                }
            )
        }

        composable("managepin") {
            ManagePinScreen(navController = navController)
        }

        composable("guarantor") { GuarantorScreen(navController) }
        composable("apply_loan") { ApplyLoanScreen(navController) }
        composable("check_loan_limit") { CheckLoanLimitScreen(navController) }
        composable("loan_balance") { LoanBalanceScreen(navController) }
        composable("transact") { TransactScreen(navController) }

        composable("otp/{phone}") { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            OtpScreen(
                navController = navController,
                phoneNumber = phone,
                onOtpVerified = { navController.navigate("dashboard") }
            )
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        PreferenceManager.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            PolytechTheme {
                PolytechApp()
            }
        }
    }
}
