package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.shafco.R

@Composable
fun NewPasswordScreen(onClose: () -> Unit = {}, onUpdatePassword: () -> Unit = {}) {
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    
    // Dialog states for professional error handling
    var showDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("") }
    var dialogMessage by remember { mutableStateOf("") }
    // Real-time mismatch detection: Turns Red if confirm doesn't match
    val isMismatch = confirmPassword.isNotEmpty() && password != confirmPassword
    // Success detection: Both match and have secure length
    val isSuccess = password.isNotEmpty() && confirmPassword.isNotEmpty() && password == confirmPassword && password.length >= 6
    if (showDialog) {
        ProfessionalResetDialog(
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
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(id = R.drawable.maskgroup),
                contentDescription = "Logo",
                modifier = Modifier.height(180.dp).fillMaxWidth(),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(10.dp))
            
            Text(
                text = "Secure New Password", 
                style = MaterialTheme.typography.headlineMedium, 
                fontWeight = FontWeight.Bold, 
                color = Color.Black
            )
            Text(
                text = "Ensure your new password is secure and easy to remember.", 
                fontSize = 14.sp, 
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
            Spacer(modifier = Modifier.height(40.dp))
            
            // First password field

            PasswordInputField(
                label = "New Password", 
                value = password, 
                onValueChange = { password = it }, 
                placeholder = "Create password",
                isError = isMismatch,
                isValid = isSuccess
            )
            Spacer(modifier = Modifier.height(20.dp))
            
            // Confirm password field (Turns red if mismatch)
            PasswordInputField(
                label = "Confirm Password", 
                value = confirmPassword, 
                onValueChange = { confirmPassword = it }, 
                placeholder = "Repeat password",
                isError = isMismatch,
                isValid = isSuccess
            )
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.clickable { onClose() }, verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                Text(text = " Back to login", fontSize = 14.sp, color = Color.Gray)
            }
            
            Spacer(modifier = Modifier.height(30.dp))
            Button(
                onClick = {
                    when {
                        password.isBlank() || confirmPassword.isBlank() -> {
                            dialogTitle = "Input Required"
                            dialogMessage = "Please complete both password fields to continue."
                            showDialog = true

                        }
                        password.length < 6 -> {
                            dialogTitle = "Security Alert"
                            dialogMessage = "Your password must be at least 6 characters long for better protection."
                            showDialog = true
                        }
                        password != confirmPassword -> {
                            dialogTitle = "Password Mismatch"
                            dialogMessage = "The passwords entered do not match. Please ensure both fields are identical."
                            showDialog = true
                        }
                        else -> {
                            onUpdatePassword()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Reset Password ➔", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
@Composable
fun ProfessionalResetDialog(title: String, message: String, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
        )  {
            Column(
                modifier = Modifier.padding(24.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            )  {
                Box(
                    modifier = Modifier.size(64.dp).background(Color(0xFFFFEBEE), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Error, contentDescription = "Alert", tint = Color.Red, modifier = Modifier.size(32.dp))
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(text = title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = message, textAlign = TextAlign.Center, fontSize = 15.sp, color = Color.DarkGray, lineHeight = 20.sp)
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                    shape = RoundedCornerShape(12.dp)
                )  {
                    Text("Acknowledge", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun PasswordInputField(
    label: String, 
    value: String, 
    onValueChange: (String) -> Unit, 
    placeholder: String,
    isError: Boolean = false,
    isValid: Boolean = false
) {
    var passwordVisible by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            isError = isError,
            placeholder = { Text(placeholder, color = Color.LightGray, fontSize = 14.sp) },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(20.dp)) },
            trailingIcon = {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 8.dp)) {
                    if (isValid && value.isNotEmpty()) {
                        Icon(Icons.Default.CheckCircle, contentDescription = "Valid", tint = Color(0xFF4CAF50), modifier = Modifier.size(22.dp))
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = "Toggle Visibility", modifier = Modifier.size(20.dp))
                    }
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = if (isError) Color.Red else if (isValid && value.isNotEmpty()) Color(0xFF4CAF50) else Color(0xFFE0E0E0),
                focusedBorderColor = if (isError) Color.Red else if (isValid && value.isNotEmpty()) Color(0xFF4CAF50) else Color.Red,
                errorBorderColor = Color.Red,
                focusedTextColor = Color.Black, // Always Black
                unfocusedTextColor = Color.Black, // Always Black
                errorTextColor = Color.Black, // Text remains black even in error state
                cursorColor = Color.Black
            )
        )
    }
}
