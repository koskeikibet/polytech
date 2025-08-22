package com.ochieng.polytech.screens.login
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.ochieng.polytech.models.OtpViewModel
import com.ochieng.polytech.screens.dashboard.PolytechBottomBar

private val fieldModifier = Modifier
    .fillMaxWidth()
    .height(56.dp)
@Composable
private fun OtpField(value: String, onChange: (String) -> Unit) {
    val colors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor   = Color(0xFFFFA726),
        unfocusedBorderColor = Color(0xFFBDBDBD),
        focusedContainerColor   = Color.White,
        unfocusedContainerColor = Color.White
    )
    OutlinedTextField(
        value = value,
        onValueChange = { if (it.length <= 6) onChange(it) },
        label = { Text("OTP Code") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        visualTransformation = PasswordVisualTransformation(),
        modifier = fieldModifier,
        shape = RoundedCornerShape(8.dp),
        colors = colors
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpScreen(
    navController: NavController,
    phoneNumber: String,
    onOtpVerified: () -> Unit,
    viewModel: OtpViewModel = viewModel()
) {
    var otp by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading
    val isVerified by viewModel.isVerified
    val errorMessage by viewModel.errorMessage
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    LaunchedEffect(Unit) { viewModel.sendOtp(phoneNumber) }

    LaunchedEffect(isVerified) { if (isVerified) onOtpVerified() }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("OTP Verification", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFAB40)),
                modifier = Modifier.height(100.dp)
            )
        },
//        bottomBar = {
//            PolytechBottomBar(
//                navController = navController,
//                currentDestination = navBackStackEntry?.destination?.route
//            )
//        }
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
                .padding(24.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(
                    "Enter the OTP sent to ${maskPhoneNumber(phoneNumber)}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.DarkGray
                )
                OtpField(otp) { otp = it }

                Button(
                    onClick = {
                        val code = otp.toIntOrNull()
                        if (code != null) viewModel.verifyOtp(phoneNumber, code)
                        else viewModel.errorMessage.value = "OTP must be numeric"
                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Verify OTP", fontSize = 16.sp) }

                OutlinedButton(
                    onClick = { viewModel.sendOtp(phoneNumber) },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Resend OTP") }

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(32.dp),
                        color = Color(0xFF8EE5EE)
                    )
                }

                errorMessage?.let {
                    Text(it, color = Color.Red, fontSize = 14.sp)
                }
            }
        }
    }
}
/* ---------- utils ---------- */
fun maskPhoneNumber(phone: String): String =
    if (phone.length >= 10) "${phone.take(3)}****${phone.takeLast(3)}" else phone
