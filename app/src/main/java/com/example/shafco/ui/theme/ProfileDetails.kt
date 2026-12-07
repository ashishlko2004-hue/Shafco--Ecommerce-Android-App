package com.example.shafco.ui.theme

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileDetailsScreen(
    onBackClick: () -> Unit = {},
    onSaveChangesClick: () -> Unit = {},
    onNotificationPreferencesClick: () -> Unit = {},
    onPaymentMethodClick: () -> Unit = {},
    onSecurityPasswordClick: () -> Unit = {}
) {
    // State variables for form fields
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var profileImageUri by remember { mutableStateOf<Uri?>(null) }

    // --- REAL-TIME VALIDATION LOGIC ---
    val isEmailValid = remember(email) {
        email.isEmpty() || android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    }

    val isPhoneValid = remember(phone) {
        val digitsOnly = phone.filter { it.isDigit() }
        phone.isEmpty() || (digitsOnly.length in 10..15)
    }

    val isFormValid = remember(fullName, email, phone, isEmailValid, isPhoneValid) {
        fullName.isNotBlank() &&
                email.isNotBlank() &&
                isEmailValid &&
                phone.isNotBlank() &&
                isPhoneValid

    }

    val scrollState = rememberScrollState()

    // Image Picker Launcher to change profile photo from device gallery
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            profileImageUri = uri
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Edit Profile Details", 
                        fontSize = 18.sp, 
                        fontWeight = FontWeight.Bold,
                        fontFamily = com.example.shafco.ui.theme.Urbanist,
                        color = Color.Black
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
                .verticalScroll(scrollState)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- 1. INTERACTIVE PROFILE PHOTO CHANGE ---
            Box(
                modifier = Modifier
                    .size(115.dp)
                    .clickable { imagePickerLauncher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                if (profileImageUri != null) {
                    AsyncImage(
                        model = profileImageUri,
                        contentDescription = "Selected Profile Picture",
                        modifier = Modifier
                            .size(105.dp)
                            .clip(CircleShape)
                            .border(2.5.dp, Color.Red, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    // Default Unknown User Avatar Icon
                    Box(
                        modifier = Modifier
                            .size(105.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFF5F5F5))
                            .border(2.5.dp, Color.Red, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Unknown User Avatar",
                            tint = Color.Gray,
                            modifier = Modifier.size(65.dp)
                        )
                    }
                }

                // Camera Icon Overlay Badge (Clickable)
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(Color.Red)
                        .border(2.dp, Color.White, CircleShape)
                        .clickable { imagePickerLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Change Photo",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Clickable "Change Profile Photo" Text Button
            TextButton(onClick = { imagePickerLauncher.launch("image/*") }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        tint = Color.Red,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Change Profile Photo",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Red
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- 2. EDITABLE PROFILE FIELDS WITH VALIDATIONS ---
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Full Name Field
                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = { Text("Full Name", fontSize = 12.sp, color = Color.Gray) },
                    placeholder = { Text("Enter your full name", fontSize = 13.sp, color = Color.LightGray) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.Red,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Red,
                        unfocusedBorderColor = Color.LightGray,
                        focusedContainerColor = Color(0xFFFAFAFA),
                        unfocusedContainerColor = Color(0xFFFAFAFA)
                    ),
                    singleLine = true
                )

                // Email Address Field with Validation
                Column {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email Address", fontSize = 12.sp, color = if (!isEmailValid && email.isNotEmpty()) Color.Red else Color.Gray) },
                        placeholder = { Text("Enter your email address", fontSize = 13.sp, color = Color.LightGray) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = null,
                                tint = if (!isEmailValid && email.isNotEmpty()) Color.Red else Color.Red,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        isError = !isEmailValid && email.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = if (!isEmailValid && email.isNotEmpty()) Color.Red else Color.Red,
                            unfocusedBorderColor = if (!isEmailValid && email.isNotEmpty()) Color.Red else Color.LightGray,
                            focusedContainerColor = Color(0xFFFAFAFA),
                            unfocusedContainerColor = Color(0xFFFAFAFA)
                        ),
                        singleLine = true
                    )
                    if (!isEmailValid && email.isNotEmpty()) {
                        Text(
                            text = "Please enter a valid email address (e.g. name@domain.com)",
                            fontSize = 11.sp,
                            color = Color.Red,
                            modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                        )
                    }
                }

                // Phone Number Field with Validation
                Column {
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone Number", fontSize = 12.sp, color = if (!isPhoneValid && phone.isNotEmpty()) Color.Red else Color.Gray) },
                        placeholder = { Text("Enter your phone number (10-15 digits)", fontSize = 13.sp, color = Color.LightGray) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = null,
                                tint = if (!isPhoneValid && phone.isNotEmpty()) Color.Red else Color.Red,
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        isError = !isPhoneValid && phone.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = if (!isPhoneValid && phone.isNotEmpty()) Color.Red else Color.Red,
                            unfocusedBorderColor = if (!isPhoneValid && phone.isNotEmpty()) Color.Red else Color.LightGray,
                            focusedContainerColor = Color(0xFFFAFAFA),
                            unfocusedContainerColor = Color(0xFFFAFAFA)
                        ),
                        singleLine = true
                    )
                    if (!isPhoneValid && phone.isNotEmpty()) {
                        Text(
                            text = "Please enter a valid phone number (minimum 10 digits)",
                            fontSize = 11.sp,
                            color = Color.Red,
                            modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                        )
                    }
                }

                // Default Delivery Address Field
                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = { Text("Default Delivery Address", fontSize = 12.sp, color = Color.Gray) },
                    placeholder = { Text("Enter your default delivery address", fontSize = 13.sp, color = Color.LightGray) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color.Red,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Red,
                        unfocusedBorderColor = Color.LightGray,
                        focusedContainerColor = Color(0xFFFAFAFA),
                        unfocusedContainerColor = Color(0xFFFAFAFA)
                    ),
                    maxLines = 2
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 3. QUICK ACCOUNT SETTINGS OPTIONS ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                border = BorderStroke(0.5.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    ProfileOptionRow(
                        title = "Saved Payment Methods",
                        onClick = onPaymentMethodClick
                    )
                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))
                    ProfileOptionRow(
                        title = "Security & Change Password",
                        onClick = onSecurityPasswordClick
                    )
                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))
                    ProfileOptionRow(
                        title = "Notification Preferences",
                        onClick = onNotificationPreferencesClick
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // --- 4. SAVE CHANGES BUTTON ---
            Button(
                onClick = onSaveChangesClick,
                enabled = isFormValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    disabledContainerColor = Color.LightGray
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "Save Changes",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun ProfileOptionRow(
    title: String,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color.Gray,
            modifier = Modifier.size(20.dp)
        )
    }
}
