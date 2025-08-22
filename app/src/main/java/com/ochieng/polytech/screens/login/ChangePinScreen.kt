package com.ochieng.polytech.screens.login

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ochieng.polytech.dataClasses.FirstLoginRequest
import com.ochieng.polytech.service.FirstLoginClient
import com.ochieng.polytech.service.PreferenceManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ChangePinScreen(onNavigateToLogin: () -> Unit) {
    var newPin by remember { mutableStateOf("") }
    var confirmNewPin by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val context = LocalContext.current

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
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            TextField(
                value = newPin,
                onValueChange = { newPin = it },
                label = { Text("New PIN") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .shadow(6.dp, RoundedCornerShape(8.dp))
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = confirmNewPin,
                onValueChange = { confirmNewPin = it },
                label = { Text("Confirm New PIN") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .shadow(6.dp, RoundedCornerShape(8.dp))
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    val phoneNumber = PreferenceManager.getPhoneNumber()
                    if (phoneNumber != null && newPin == confirmNewPin && newPin.isNotBlank()) {
                        isLoading = true
                        CoroutineScope(Dispatchers.IO).launch {
                            val response = try {
                                FirstLoginClient.firstLoginService.changePin(
                                    FirstLoginRequest(
                                        phoneNumber = phoneNumber,
                                        NewPin = newPin,
                                        ConfirmPin = confirmNewPin
                                    )
                                )
                            } catch (e: Exception) {
                                null
                            }
                            withContext(Dispatchers.Main) {
                                isLoading = false
                                if (response?.isSuccessful == true) {
                                    onNavigateToLogin()
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Failed to change PIN",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                        }
                    } else {
                        Toast.makeText(
                            context,
                            "Pins must match and not be empty",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier
                    .shadow(6.dp, RoundedCornerShape(8.dp))
                    .width(200.dp)
            ) {
                Text(if (isLoading) "Loading..." else "Change PIN", fontSize = 18.sp)
            }
        }
    }
}
