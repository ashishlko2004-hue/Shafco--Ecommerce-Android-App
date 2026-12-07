package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.ui.theme.Urbanist
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

data class MapStoreLocation(
    val id: Int,
    val name: String,
    val address: String,
    val position: LatLng,
    val distance: String,
    val phone: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapViewScreen(
    onBackClick: () -> Unit = {}
) {
    // 📍 Sample Store Outlets (Annotations / Markers)
    val storeLocations = listOf(
        MapStoreLocation(
            id = 1,
            name = "Shafco Dubai Mall Outlet",
            address = "Financial Center Rd, Dubai, UAE",
            position = LatLng(25.1972, 55.2744),
            distance = "1.2 km away",
            phone = "+971 4 123 4567"
        ),
        MapStoreLocation(
            id = 2,
            name = "Shafco Boutique 1 Center",
            address = "Jumeirah Beach Road, Dubai, UAE",
            position = LatLng(25.2048, 55.2708),
            distance = "3.5 km away",
            phone = "+971 4 987 6543"
        ),
        MapStoreLocation(
            id = 3,
            name = "Shafco Fashion Hub",
            address = "Karama Shopping Complex, Dubai, UAE",
            position = LatLng(25.2421, 55.3023),
            distance = "5.0 km away",
            phone = "+971 4 456 7890"
        ),
        MapStoreLocation(
            id = 4,
            name = "Shafco Beauty & Accessories",
            address = "Deira City Centre, Dubai, UAE",
            position = LatLng(25.2517, 55.3331),
            distance = "7.8 km away",
            phone = "+971 4 321 0987"
        )
    )

    var selectedStore by remember { mutableStateOf(storeLocations[0]) }

    // Center camera on the first store
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(selectedStore.position, 12f)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Store Locations & Outlets",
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
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // --- 1. GOOGLE MAP VIEW WITH ANNOTATIONS / MARKERS ---
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                uiSettings = MapUiSettings(
                    zoomControlsEnabled = true,
                    compassEnabled = true
                )
            ) {
                // Render Marker / Annotation for each Store Location
                storeLocations.forEach { store ->
                    val markerState = rememberMarkerState(position = store.position)

                    Marker(
                        state = markerState,
                        title = store.name,
                        snippet = store.address,
                        onClick = {
                            selectedStore = store
                            false
                        }
                    )
                }
            }

            // --- 2. FULL HEIGHT SCROLLABLE STORE CARDS COLUMN (EXTENDING DOWN TO BOTTOM) ---
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(storeLocations) { store ->
                        val isSelected = store.id == selectedStore.id

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedStore = store
                                    cameraPositionState.position =
                                        CameraPosition.fromLatLngZoom(store.position, 13f)
                                },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(if (isSelected) 8.dp else 3.dp),
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 0.5.dp,
                                color = if (isSelected) Color.Red else Color.LightGray
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(36.dp)
                                                .clip(CircleShape)
                                                .background(if (isSelected) Color(0xFFFDF2F2) else Color(0xFFF5F5F5)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Storefront,
                                                contentDescription = null,
                                                tint = if (isSelected) Color.Red else Color.DarkGray,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = store.name,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.Black,
                                                maxLines = 1
                                            )
                                            Text(
                                                text = store.distance,
                                                fontSize = 11.sp,
                                                color = Color.Red,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Place,
                                        contentDescription = null,
                                        tint = Color.Gray,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = store.address,
                                        fontSize = 11.sp,
                                        color = Color.Gray,
                                        maxLines = 1
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(
                                        onClick = { },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(34.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                        shape = RoundedCornerShape(6.dp),
                                        contentPadding = PaddingValues(0.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Navigation,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Get Directions",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }

                                    OutlinedButton(
                                        onClick = { },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(34.dp),
                                        shape = RoundedCornerShape(6.dp),
                                        border = BorderStroke(1.dp, Color.LightGray),
                                        contentPadding = PaddingValues(0.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Phone,
                                            contentDescription = null,
                                            tint = Color.Black,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "Call Store",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.Black
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
