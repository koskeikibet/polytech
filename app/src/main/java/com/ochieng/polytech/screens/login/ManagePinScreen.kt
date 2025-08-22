package com.ochieng.polytech.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.ochieng.polytech.dataClasses.ManagePinRequest
import com.ochieng.polytech.models.ManagePinViewModel
import com.ochieng.polytech.service.PreferenceManager

private val pinFieldModifier = Modifier
    .fillMaxWidth()
    .height(52.dp)

@Composable
private fun PinField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    val pinColors = OutlinedTextFieldDefaults.colors(
        unfocusedContainerColor = Color.White,
        focusedContainerColor = Color.White,
        focusedBorderColor = Color(0xFFFFA726),
        unfocusedBorderColor = Color(0xFFBDBDBD),
        cursorColor = Color.Black,
        focusedTextColor = Color.Black,
        unfocusedTextColor = Color.Black
    )

    OutlinedTextField(
        value = value,
        onValueChange = { if (it.length <= 6) onValueChange(it) },
        placeholder = { Text(placeholder, color = Color.Gray) },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        shape = RoundedCornerShape(8.dp),
        modifier = pinFieldModifier,
        colors = pinColors
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManagePinScreen(
    navController: NavController,
    viewModel: ManagePinViewModel = viewModel()
) {
    var oldPin by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }
    var confirmPin by remember { mutableStateOf("") }
    var showMismatchError by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    val statusMessage by viewModel.statusMessage.collectAsState()
    val phoneNumber = PreferenceManager.getPhoneNumber()

    LaunchedEffect(statusMessage) { if (statusMessage.isNotBlank()) showDialog = true }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manage PIN") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFA726))
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFFFF59D), Color(0xFFFFA726))
                    )
                )
                .padding(innerPadding)
                .padding(16.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Change your PIN", fontSize = 18.sp)

                PinField(oldPin,     { oldPin = it },     "Old PIN")
                PinField(newPin,     { newPin = it },     "New PIN")
                PinField(confirmPin, { confirmPin = it }, "Confirm PIN")

                if (showMismatchError) {
                    Text("PINs do not match!", color = Color.Red, fontSize = 14.sp)
                }

                Button(
                    onClick = {
                        if (newPin == confirmPin && newPin.length ==4) {
                            showMismatchError = false
                            viewModel.changePin(
                                ManagePinRequest(
                                    phoneNumber = phoneNumber ?: "",
                                    OldPin      = oldPin,
                                    NewPin      = newPin,
                                    ConfirmPin  = confirmPin
                                )
                            )
                        } else showMismatchError = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Change PIN") }
            }
        }

        /* ---------- Response dialog ---------- */
        if (showDialog) {
            val isSuccess = statusMessage.contains("success", ignoreCase = true)

            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = {
                    Text(
                        text  = if (isSuccess) "Success" else "Error",
                        color = if (isSuccess) Color(0xFF2E7D32) else Color(0xFFC62828)
                    )
                },
                text = {
                    Text(
                        text  = statusMessage,
                        color = if (isSuccess) Color(0xFF2E7D32) else Color(0xFFC62828)
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        showDialog = false
                        viewModel.clearStatusMessage()
                        if (isSuccess) {
                            PreferenceManager.clear()
                            navController.navigate("login") {
                                popUpTo(0)
                                launchSingleTop = true
                            }
                        }
                    }) { Text("OK") }
                }
            )
        }
    }
}
