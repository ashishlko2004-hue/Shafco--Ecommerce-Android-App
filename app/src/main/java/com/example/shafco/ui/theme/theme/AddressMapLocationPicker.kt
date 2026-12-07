package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GpsFixed
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.shafco.ui.theme.Urbanist
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@Composable
fun AddressMapLocationPickerDialog(
    onDismiss: () -> Unit,
    onAddressConfirmed: (formattedAddress: String) -> Unit
) {
    // Initial Live India Location (Connaught Place, New Delhi, India)
    var currentLatLng by remember { mutableStateOf(LatLng(28.6139, 77.2090)) }
    var trackedAreaAddress by remember { mutableStateOf("Connaught Place, Central Delhi, Delhi NCR, India") }
    var houseNumber by remember { mutableStateOf("") }
    var pincode by remember { mutableStateOf("110001") }
    var isLocating by remember { mutableStateOf(false) }

    val markerState = rememberMarkerState(position = currentLatLng)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(currentLatLng, 15f)
    }

    // Function to simulate live GPS location tracking
    fun detectLiveLocation() {
        isLocating = true
        currentLatLng = LatLng(28.6139, 77.2090)
        markerState.position = currentLatLng
        cameraPositionState.position = CameraPosition.fromLatLngZoom(currentLatLng, 16f)
        trackedAreaAddress = "Connaught Place, Central Delhi, Delhi NCR, India"
        pincode = "110001"
        isLocating = false
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.90f)
                .padding(8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Top Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = Color.Red,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Auto GPS Location Tracker 🎯",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Urbanist,
                            color = Color.Black
                        )
                    }

                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Gray)
                    }
                }

                HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))

                // --- 1. DETECT MY LIVE GPS LOCATION BUTTON ---
                Button(
                    onClick = { detectLiveLocation() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.GpsFixed,
                        contentDescription = "GPS",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isLocating) "Tracking GPS Location..." else "Detect My Live GPS Location 🎯",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // --- 2. INTERACTIVE GOOGLE MAP (LIVE GPS LOCATION) ---
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        GoogleMap(
                            modifier = Modifier.fillMaxSize(),
                            cameraPositionState = cameraPositionState,
                            uiSettings = MapUiSettings(
                                zoomControlsEnabled = true,
                                myLocationButtonEnabled = true
                            ),
                            onMapClick = { newLatLng ->
                                markerState.position = newLatLng
                                currentLatLng = newLatLng
                            }
                        ) {
                            Marker(
                                state = markerState,
                                title = "Your Tracked Location",
                                snippet = trackedAreaAddress
                            )
                        }

                        // Floating Recenter Pin Button
                        IconButton(
                            onClick = { detectLiveLocation() },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp)
                                .size(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.White)
                        ) {
                            Icon(
                                imageVector = Icons.Default.MyLocation,
                                contentDescription = "Recenter",
                                tint = Color.Red,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // --- 3. AUTO-TRACKED ADDRESS INPUT FIELDS ---
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Auto-Tracked Area Address
                    OutlinedTextField(
                        value = trackedAreaAddress,
                        onValueChange = { trackedAreaAddress = it },
                        label = { Text("Auto-Tracked Location Address", fontSize = 11.sp) },
                        leadingIcon = {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.Red, modifier = Modifier.size(18.dp))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red)
                    )

                    // House / Flat Number
                    OutlinedTextField(
                        value = houseNumber,
                        onValueChange = { houseNumber = it },
                        label = { Text("House / Flat / Building No. (Optional)", fontSize = 11.sp) },
                        placeholder = { Text("e.g. Flat 302, Green Park", fontSize = 12.sp, color = Color.LightGray) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red)
                    )

                    // India Pincode
                    OutlinedTextField(
                        value = pincode,
                        onValueChange = { pincode = it },
                        label = { Text("Pincode (Postal Code)", fontSize = 11.sp) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // --- 4. CONFIRM LOCATION BUTTON ---
                Button(
                    onClick = {
                        val fullAddress = if (houseNumber.isNotBlank()) "$houseNumber, $trackedAreaAddress - $pincode" else "$trackedAreaAddress - $pincode"
                        onAddressConfirmed(fullAddress)
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Confirm Tracked Location & Address 📍",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}
