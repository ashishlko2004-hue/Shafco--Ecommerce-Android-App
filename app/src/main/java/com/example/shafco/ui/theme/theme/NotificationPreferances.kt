package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Sell
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.ui.theme.Urbanist

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationPreferances(
    onBackClick: () -> Unit = {}
) {
    var generalNotifications by remember { mutableStateOf(true) }
    var orderUpdates by remember { mutableStateOf(true) }
    var promoOffers by remember { mutableStateOf(true) }
    var discountAlerts by remember { mutableStateOf(false) }
    var systemSettings by remember { mutableStateOf(true) }

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Notification Preferences",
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
                .verticalScroll(scrollState)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Manage Push Notifications",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )
            // 1. General Notifications
            NotificationPreferenceToggle(
                icon = Icons.Outlined.Notifications,
                title = "General Notifications",
                subtitle = "Receive account updates and security alerts",
                checked = generalNotifications,
                onCheckedChange = { generalNotifications = it}
            )
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 10.dp))

            // 2. Order Status Updates
            NotificationPreferenceToggle(
                icon = Icons.Outlined.LocalShipping,
                title = "Order Status Updates",
                subtitle = "Get real-time tracking for your orders",
                checked = orderUpdates,
                onCheckedChange = { orderUpdates = it }
            )

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 10.dp))

            // 3. Promotional Offers
            NotificationPreferenceToggle(
                icon = Icons.Outlined.LocalOffer,
                title = "Promotional Offers",
                subtitle = "Exclusive deals and new collection arrivals",
                checked = promoOffers,
                onCheckedChange = { promoOffers = it }
            )

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 10.dp))

            // 4. Price Drop Alerts
            NotificationPreferenceToggle(
                icon = Icons.Outlined.Sell,
                title = "Price Drop Alerts",
                subtitle = "Notifications when items in your Wishlist go on sale",
                checked = discountAlerts,
                onCheckedChange = { discountAlerts = it }
            )

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 10.dp))

            // 5. System Settings
            NotificationPreferenceToggle(
                icon = Icons.Outlined.Settings,
                title = "App Push Settings",
                subtitle = "Allow app pop-ups and sound notifications",
                checked = systemSettings,
                onCheckedChange = { systemSettings = it }
            )

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
fun NotificationPreferenceToggle(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left Icon in Red Round Background Badge
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFF0F0)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color.Red,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        // Title & Subtitle Column
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 2.dp)
            )
        }

        // Right Switch
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color.Red,
                uncheckedThumbColor = Color.Gray,
                uncheckedTrackColor = Color(0xFFE0E0E0)
            )
        )
    }
}
