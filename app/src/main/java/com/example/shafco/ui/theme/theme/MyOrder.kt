package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.R
import com.example.shafco.ui.theme.Urbanist

data class OrderItemData( 
    val orderId: String,
    val color: String,
    val status: String,
    val title: String,
    val price: String,
    val imageRes: Int
)

@Composable
fun MyOrderScreen(
    onBackClick: () -> Unit = {},
    onCancelOrderClick: () -> Unit = {},
    onViewDetailsClick: () -> Unit = {}
) {
    var selectedFilterTab by remember { mutableIntStateOf(0) }
    val filterTabs = listOf("All Orders", "Delivered", "Pending", "Cancelled")

    // Orders Data using R.drawable
    val ordersList = remember {
        listOf(
            OrderItemData(
                orderId = "ORD#98234",
                color = "Colour: Red    Size: M",
                status = "Delivered",
                title = "Hijab Instan Marsha Casual Segi Empat",
                price = "Rp 250.55",
                imageRes = R.drawable.orderimage1
            ),
            OrderItemData(
                orderId = "ORD#98112",
                color = "Colour: Black  Size: L",
                status = "In Transit",
                title = "Designer Burkha Collection",
                price = "Rp 320.00",
                imageRes = R.drawable.orderimage2
            ),
            OrderItemData(
                orderId = "ORD#97554",
                color = "Colour: Pink   Size: S",
                status = "Delivered",
                title = "Premium Silk Hijab",
                price = "Rp 180.00",
                imageRes = R.drawable.orderimage3
            )
        )
    }

    Scaffold(
        topBar = {
            Surface(
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                    Text(
                        text = "My Orders",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF8F9FA))
        ) {
            // --- TOP BANNER CARD ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(130.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Red),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Track & Manage Your Orders",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Urbanist
                        )
                        Text(
                            text = "View order tracking timeline, details, or cancel active orders easily.",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 12.sp,
                            fontFamily = Urbanist,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }

            // --- FILTER TABS ---
            ScrollableTabRow(
                selectedTabIndex = selectedFilterTab,
                containerColor = Color.White,
                contentColor = Color.Red,
                edgePadding = 16.dp,
                divider = {}
            ) {
                filterTabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedFilterTab == index,
                        onClick = {
                            selectedFilterTab = index
                            if (title == "Cancelled") {
                                onCancelOrderClick()
                            }
                        },
                        text = {
                            Text(
                                text = title,
                                fontSize = 13.sp,
                                fontWeight = if (selectedFilterTab == index) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedFilterTab == index) Color.Red else Color.Gray
                            )
                        }
                    )
                }
            }

            // --- ORDERS LIST ---
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(ordersList) { order ->
                    OrderCardItem(
                        order = order,
                        onViewDetailsClick = onViewDetailsClick,
                        onCancelOrderClick = onCancelOrderClick
                    )
                }
            }
        }
    }
}

@Composable
fun OrderCardItem(
    order: OrderItemData,
    onViewDetailsClick: () -> Unit = {},
    onCancelOrderClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header: Order ID & Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = order.orderId,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Color.Gray
                )
                Surface(
                    color = if (order.status == "Delivered") Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = order.status,
                        color = if (order.status == "Delivered") Color(0xFF2E7D32) else Color(0xFFE65100),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color(0xFFEEEEEE))
            Spacer(modifier = Modifier.height(10.dp))

            // Body: Image + Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = order.imageRes),
                    contentDescription = order.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(65.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(0.5.dp, Color.LightGray, RoundedCornerShape(8.dp))
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = order.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                    Text(
                        text = order.color,
                        fontSize = 12.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    Text(
                        text = order.price,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = Color.Red,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Action Buttons Row: Cancel Order + View Details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onCancelOrderClick,
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, Color.Red),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text("Cancel Order", fontSize = 11.sp, color = Color.Red, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = onViewDetailsClick,
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp)
                ) {
                    Text("View Order Details", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
