package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OtpCodeScreen(email: String, onBackClick: () -> Unit, onContinueClick: () -> Unit) {
    var code1 by remember { mutableStateOf("") }
    var code2 by remember { mutableStateOf("") }
    var code3 by remember { mutableStateOf("") }
    var code4 by remember { mutableStateOf("") }

    // FocusRequesters for automatic focus switching
    val focusRequester1 = remember { FocusRequester() }
    val focusRequester2 = remember { FocusRequester() }
    val focusRequester3 = remember { FocusRequester() }
    val focusRequester4 = remember { FocusRequester() }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            Text(
                text = "Enter OTP Code",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Row(modifier = Modifier.padding(top = 12.dp)) {
                Text(text = "We send a code to ", fontSize = 14.sp, color = Color.Gray)
                Text(text = email, fontSize = 14.sp, color = Color.Red)
            }

            Spacer(modifier = Modifier.height(48.dp))

            // OTP Input Boxes with Auto-Focus Logic
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OtpBox(
                    value = code1,
                    onValueChange = {
                        if (it.length <= 1) {
                            code1 = it
                            if (it.isNotEmpty()) focusRequester2.requestFocus()
                        }
                    },
                    modifier = Modifier.focusRequester(focusRequester1)
                )
                OtpBox(
                    value = code2,
                    onValueChange = {
                        if (it.length <= 1) {
                            code2 = it
                            if (it.isNotEmpty()) focusRequester3.requestFocus()
                            else focusRequester1.requestFocus()
                        }
                    },
                    modifier = Modifier.focusRequester(focusRequester2)
                )
                OtpBox(
                    value = code3,
                    onValueChange = {
                        if (it.length <= 1) {
                            code3 = it
                            if (it.isNotEmpty()) focusRequester4.requestFocus()
                            else focusRequester2.requestFocus()
                        }
                    },
                    modifier = Modifier.focusRequester(focusRequester3)
                )
                OtpBox(
                    value = code4,
                    onValueChange = {
                        if (it.length <= 1) {
                            code4 = it
                            if (it.isEmpty()) focusRequester3.requestFocus()
                        }
                    },
                    modifier = Modifier.focusRequester(focusRequester4)
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Row {
                Text(text = "Don't receive the code ", fontSize = 14.sp, color = Color.Gray)
                Text(
                    text = "Resend code",
                    fontSize = 14.sp,
                    color = Color.Red,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { /* Resend logic */ }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.clickable { onBackClick() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = Color.Gray
                )
                Text(text = " Back to login", fontSize = 14.sp, color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = onContinueClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Continue", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun OtpBox(value: String, onValueChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .size(65.dp)
            .border(
                width = 1.dp,
                color = if (value.isNotEmpty()) Color.Red else Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            ),
        textStyle = LocalTextStyle.current.copy(
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Color.Black
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color.Red,
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black
        )
    )
}
