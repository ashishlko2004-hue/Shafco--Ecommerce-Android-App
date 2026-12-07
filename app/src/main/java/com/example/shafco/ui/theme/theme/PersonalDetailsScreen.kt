package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.shafco.R

@Composable
fun PersonalDetailsScreen(onComplete: () -> Unit) {
    var phoneNumber by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("") }
    var dialogMessage by remember { mutableStateOf("") }
    if (showDialog) {
        ProfessionalErrorDialog(
            title = dialogTitle,
            message = dialogMessage,
            onDismiss = { showDialog = false }
        )
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(id = R.drawable.maskgroup),
                contentDescription = "Logo",
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Personal Details",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Please provide additional information",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            CustomInputField(
                label = "Phone Number",
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                placeholder = "Enter your phone number",
                leadingIcon = Icons.Default.Phone,
                keyboardType = KeyboardType.Phone,
                isValid = phoneNumber.length >= 10,
                isError = phoneNumber.isNotEmpty() && phoneNumber.length < 10
            )
            Spacer(modifier = Modifier.height(16.dp))
            CustomInputField(
                label = "Address",
                value = address,
                onValueChange = { address = it },
                placeholder = "Enter your address",
                leadingIcon = Icons.Default.LocationOn,
                isValid = address.isNotBlank(),
                isError = false
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    if (phoneNumber.isBlank() || address.isBlank()) {
                        dialogTitle = "Missing Information"
                        dialogMessage = "Please fill in all fields to proceed."
                        showDialog = true
                    } else if (phoneNumber.length < 10) {
                        dialogTitle = "Invalid Phone Number"
                        dialogMessage = "Please enter a valid phone number."
                        showDialog = true
                    } else {
                        onComplete()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Complete Registration ➔",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
