package com.ochieng.polytech.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ochieng.polytech.R
import com.ochieng.polytech.models.LoginUiState
import com.ochieng.polytech.models.LoginViewModel

@Composable
fun LoginScreen(
    onNavigateToDashboard: () -> Unit,
    onNavigateToChangePin: () -> Unit,
    onNavigateToOtp: (String) -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    var phoneNumber by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()

    var showErrorDialog by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    var hasNavigated by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .then(if (uiState is LoginUiState.Loading) Modifier.blur(8.dp) else Modifier)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.main_logo),
                    contentDescription = "Polytech Logo",
                    modifier = Modifier
                        .size(150.dp)
                        .shadow(12.dp, RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.height(32.dp))

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    placeholder = { Text("Phone Number", color = Color.Gray, fontSize = 14.sp) },
                    leadingIcon = {
                        Row(
                            modifier = Modifier.padding(end = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.phone),
                                contentDescription = "Phone Icon",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .height(20.dp)
                                    .width(1.dp)
                                    .background(Color.LightGray)
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 46.dp),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black,
                        unfocusedBorderColor = Color.Gray,
                        focusedBorderColor = Color.White,
                        cursorColor = Color.Black
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = pin,
                    onValueChange = { pin = it },
                    placeholder = { Text("Enter PIN", color = Color.Gray, fontSize = 14.sp) },
                    visualTransformation = PasswordVisualTransformation(),
                    leadingIcon = {
                        Row(
                            modifier = Modifier.padding(end = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.lock),
                                contentDescription = "Lock Icon",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .height(20.dp)
                                    .width(1.dp)
                                    .background(Color.LightGray)
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 46.dp), // <-- Updated
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedTextColor = Color.Black,
                        focusedTextColor = Color.Black,
                        unfocusedBorderColor = Color.Gray,
                        focusedBorderColor = Color.White,
                        cursorColor = Color.Black
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        viewModel.login(phoneNumber, pin)
                        hasNavigated = false
                    },
                    modifier = Modifier
                        .height(44.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(2.dp)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    )
                ) {
                    Text("Login", fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))

                when (uiState) {
                    is LoginUiState.Error -> {
                        val message = (uiState as LoginUiState.Error).message
                        errorMessage = message
                        showErrorDialog = true
                    }

                    is LoginUiState.Success -> {
                        val firstLogin = (uiState as LoginUiState.Success).firstLogin
                        if (!hasNavigated) {
                            hasNavigated = true
                            when (firstLogin) {
                                1 -> onNavigateToChangePin()
                                2 -> onNavigateToOtp(phoneNumber)
                                else -> {
                                    errorMessage = "Unexpected login status. Please contact support."
                                    showErrorDialog = true
                                }
                            }
                        }

                    }

                    else -> {}
                }

                if (showErrorDialog) {
                    AlertDialog(
                        onDismissRequest = { showErrorDialog = false },
                        confirmButton = {
                            TextButton(onClick = {
                                showErrorDialog = false
                                phoneNumber = ""
                                pin = ""
                                viewModel.resetState()
                            }) {
                                Text("OK", color = Color(0xFFEF6C00), fontWeight = FontWeight.Bold)
                            }
                        },
                        title = {
                            Text("Login Error", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        },
                        text = {
                            Text(errorMessage, fontSize = 16.sp)
                        },
                        containerColor = Color.White,
                        titleContentColor = Color(0xFFD84315),
                        textContentColor = Color.Black
                    )
                }
            }
        }

        if (uiState is LoginUiState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color(0xFF8EE5EE))
            }
        }
    }
}
