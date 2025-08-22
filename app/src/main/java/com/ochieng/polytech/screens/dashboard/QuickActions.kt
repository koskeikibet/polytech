package com.ochieng.polytech.screens.dashboard
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ochieng.polytech.R

@Composable
fun QuickActions(navController: NavController) {
    val labelColor = Color(0xFF00008B)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(12.dp)),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                ActionIconButton(
                    navController,
                    "loan_balance",
                    R.drawable.loan_balance,
                    "Loan Balance",
                    labelColor
                )
                Spacer(modifier = Modifier.height(16.dp))
                ActionIconButton(
                    navController,
                    "apply_loan",
                    R.drawable.apply,
                    "Apply Loan",
                    labelColor
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                ActionIconButton(
                    navController,
                    "check_loan_limit",
                    R.drawable.limit,
                    "Loan Limit",
                    labelColor
                )
                Spacer(modifier = Modifier.height(16.dp))

                ActionIconButton(
                    navController,
                    "depositToLoans",
                    R.drawable.repay,
                    "Repay Loan",
                    labelColor
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                ActionIconButton(
                    navController,
                    "guarantor",
                    R.drawable.guarantor,
                    "Guarantor",
                    labelColor
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                ActionIconButton(
                    navController,
                    "loans_guaranteed",
                    R.drawable.bills,
                    "Guaranteed",
                    labelColor
                )
            }
        }
    }
}
