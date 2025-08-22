package com.ochieng.polytech.screens.transactions
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.R
import com.ochieng.polytech.screens.dashboard.ActionIconButton
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactScreen(navController: NavController) {
    val labelColor = Color.White
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = backgroundGradient)
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Transact", fontWeight = FontWeight.Bold)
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

                    colors = TopAppBarDefaults.mediumTopAppBarColors(containerColor = Color(0xFFFFAB40))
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
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Choose a Transaction",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp))
                        .background(
                            color = Color(0xFF00008B),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ActionIconButton(
                            navController,
                            "deposit",
                            R.drawable.deposit,
                            "Deposit",
                            labelColor
                        )
                        ActionIconButton(
                            navController,
                            "balance",
                            R.drawable.balance,
                            "Balance",
                            labelColor
                        )
                        ActionIconButton(
                            navController,
                            "guarantor",
                            R.drawable.guarantor,
                            "Guarantor",
                            labelColor
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ActionIconButton(
                            navController,
                            "withdraw",
                            R.drawable.transact,
                            "Withdraw",
                            labelColor
                        )
                        ActionIconButton(
                            navController,
                            "ministatement",
                            R.drawable.statement,
                            "Statement",
                            labelColor
                        )
                        Spacer(modifier = Modifier.width(72.dp))
                    }
                }
            }
        }
    }
}
