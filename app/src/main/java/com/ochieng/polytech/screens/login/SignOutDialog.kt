package com.ochieng.polytech.screens.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SignOutDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Sign Out") },
        text = {
            Column {
                Text(text = "Are you sure you want to sign out?")
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "No",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable { onDismiss() }
                    )
                    Text(
                        text = "Yes",
                        fontSize = 16.sp,
                        modifier = Modifier
                            .padding(8.dp)
                            .clickable { onConfirm() }
                    )
                }
            }
        },
        confirmButton = {},
        dismissButton = {}
    )
}
