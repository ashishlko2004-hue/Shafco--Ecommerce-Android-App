package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.ui.theme.Urbanist

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNewAddressScreen(
    onBackClick: () -> Unit = {},
    onAddressSaved: (formattedAddress: String) -> Unit = {}
) {
    var fullName by remember { mutableStateOf("Jenny Wilson") }
    var phoneNumber by remember { mutableStateOf("+91 98765 43210") }
    var houseNumber by remember { mutableStateOf("Flat 302, Green Park Apartments") }
    var streetArea by remember { mutableStateOf("Connaught Place, Central Delhi, Delhi NCR") }
    var pincode by remember { mutableStateOf("110001") }
    var selectedAddressType by remember { mutableIntStateOf(1) } // 1: Home, 2: Work, 3: Other
    var isDefaultAddress by remember { mutableStateOf(true) }
    var showAddressMapPicker by remember { mutableStateOf(false) }

    val isFormValid = fullName.isNotBlank() && phoneNumber.isNotBlank() && houseNumber.isNotBlank() && pincode.isNotBlank()

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Add New Delivery Address",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = Urbanist,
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
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)
                ) {
                    Button(
                        onClick = {
                            val formatted = "$houseNumber, $streetArea - $pincode, India"
                            onAddressSaved(formatted)
                            onBackClick()
                        },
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
                            text = "Save Address 📍",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            // --- 1. PICK LOCATION ON INDIA MAP GPS BUTTON ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showAddressMapPicker = true },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F0)),
                border = BorderStroke(1.dp, Color.Red)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Map,
                        contentDescription = "Map GPS",
                        tint = Color.Red,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Pick Location on Live GPS Map 🎯", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Red)
                        Text("Auto-detect location or pin on India Map", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 2. ADDRESS FORM FIELDS ---
            Text("Recipient Information", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(10.dp))

            // Full Name
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = { Text("Full Name", fontSize = 12.sp) },
                placeholder = { Text("e.g. Jenny Wilson", fontSize = 13.sp, color = Color.LightGray) },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Phone Number
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                label = { Text("Mobile Phone Number", fontSize = 12.sp) },
                placeholder = { Text("e.g. +91 98765 43210", fontSize = 13.sp, color = Color.LightGray) },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(16.dp))

            Text("Address Details", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(10.dp))

            // House / Flat No.
            OutlinedTextField(
                value = houseNumber,
                onValueChange = { houseNumber = it },
                label = { Text("House / Flat / Building Name", fontSize = 12.sp) },
                placeholder = { Text("e.g. Flat 302, Green Park", fontSize = 13.sp, color = Color.LightGray) },
                leadingIcon = { Icon(Icons.Default.Home, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Street / Locality Area
            OutlinedTextField(
                value = streetArea,
                onValueChange = { streetArea = it },
                label = { Text("Street / Area / Locality (City, State)", fontSize = 12.sp) },
                placeholder = { Text("e.g. Connaught Place, New Delhi", fontSize = 13.sp, color = Color.LightGray) },
                leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(12.dp))

            // India Pincode
            OutlinedTextField(
                value = pincode,
                onValueChange = { pincode = it },
                label = { Text("Pincode (6-digit Postal Code)", fontSize = 12.sp) },
                placeholder = { Text("e.g. 110001", fontSize = 13.sp, color = Color.LightGray) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(20.dp))

            // --- 3. SAVE AS TAG (HOME / WORK / OTHER) ---
            Text("Save Address As", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = selectedAddressType == 1,
                    onClick = { selectedAddressType = 1 },
                    label = { Text("Home 🏠", fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color.Red,
                        selectedLabelColor = Color.White,
                        containerColor = Color(0xFFFAFAFA),
                        labelColor = Color.Black
                    )
                )

                FilterChip(
                    selected = selectedAddressType == 2,
                    onClick = { selectedAddressType = 2 },
                    label = { Text("Work 💼", fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color.Red,
                        selectedLabelColor = Color.White,
                        containerColor = Color(0xFFFAFAFA),
                        labelColor = Color.Black
                    )
                )

                FilterChip(
                    selected = selectedAddressType == 3,
                    onClick = { selectedAddressType = 3 },
                    label = { Text("Other 📍", fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color.Red,
                        selectedLabelColor = Color.White,
                        containerColor = Color(0xFFFAFAFA),
                        labelColor = Color.Black
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Default Address Checkbox
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isDefaultAddress = !isDefaultAddress }
            ) {
                Checkbox(
                    checked = isDefaultAddress,
                    onCheckedChange = { isDefaultAddress = it },
                    colors = CheckboxDefaults.colors(checkedColor = Color.Red)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Set as Default Delivery Address", fontSize = 13.sp, color = Color.Black)
            }

            Spacer(modifier = Modifier.height(30.dp))
        }

        // --- INTERACTIVE INDIA MAP GPS LOCATION PICKER DIALOG ---
        if (showAddressMapPicker) {
            AddressMapLocationPickerDialog(
                onDismiss = { showAddressMapPicker = false },
                onAddressConfirmed = { trackedAddress ->
                    streetArea = trackedAddress
                }
            )
        }
    }
}
