package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.EditLocationAlt
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.QrCode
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutPaymentScreen(
    productName: String = "Hijab Instant Marsha Casual",
    productPrice: String = "Rp 250.55",
    onBackClick: () -> Unit = {},
    onPayAndPlaceOrderClick: () -> Unit = {},
    onAddNewAddressClick: () -> Unit = {}
) {
    var selectedPaymentMethod by remember { mutableIntStateOf(1) } // 1: Visa, 2: COD, 3: UPI
    var deliveryAddress by remember { mutableStateOf("Flat 302, Connaught Place, New Delhi, Delhi NCR - 110001, India") }
    var showAddressMapPicker by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Checkout & Payment",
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
                shadowElevation = 10.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)
                ) {
                    Button(
                        onClick = onPayAndPlaceOrderClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Pay & Place Order ($productPrice)",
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
            // --- 1. ORDER ITEM SUMMARY PREVIEW ---
            Text("Order Summary", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                border = BorderStroke(0.5.dp, Color.LightGray)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.productdetails),
                        contentDescription = productName,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(productName, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
                        Text("Color: Dusty Pink | Size: M | Qty: 1", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
                        Text(productPrice, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Red, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 2. INTERACTIVE INDIA MAP DELIVERY ADDRESS CARD WITH ADD NEW ADDRESS ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Delivery Address (India)", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    TextButton(onClick = onAddNewAddressClick) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.Red, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text("Add New Address", fontSize = 11.sp, color = Color.Red, fontWeight = FontWeight.Bold)
                    }

                    TextButton(onClick = { showAddressMapPicker = true }) {
                        Icon(Icons.Default.EditLocationAlt, contentDescription = null, tint = Color.Red, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text("Map 📍", fontSize = 11.sp, color = Color.Red, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showAddressMapPicker = true },
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                border = BorderStroke(0.5.dp, Color.LightGray)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.Red, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Jenny Wilson (+91 98765 43210)", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text(deliveryAddress, fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 3. SELECT PAYMENT METHOD ---
            Text("Select Payment Option", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(10.dp))

            CheckoutPaymentOption(
                icon = Icons.Default.CreditCard,
                title = "Visa Card (**** 4821)",
                subtitle = "Fast 1-click checkout with saved card",
                isSelected = selectedPaymentMethod == 1,
                onClick = { selectedPaymentMethod = 1 }
            )

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))

            CheckoutPaymentOption(
                icon = Icons.Default.Payments,
                title = "Cash on Delivery (COD)",
                subtitle = "Pay cash when item arrives at your doorstep",
                isSelected = selectedPaymentMethod == 2,
                onClick = { selectedPaymentMethod = 2 }
            )

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))

            CheckoutPaymentOption(
                icon = Icons.Default.QrCode,
                title = "UPI / Instant QR Payment",
                subtitle = "Google Pay, PhonePe, Paytm, BHIM UPI",
                isSelected = selectedPaymentMethod == 3,
                onClick = { selectedPaymentMethod = 3 }
            )

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(16.dp))

            // --- 4. PRICE SUMMARY BREAKDOWN ---
            Text("Order Amount Summary", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            CheckoutAmountRow("Product Price", productPrice)
            CheckoutAmountRow("Delivery Fee", "Rp 15.000")
            CheckoutAmountRow("Promo Discount", "-Rp 10.000", isDiscount = true)
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))
            CheckoutAmountRow("Total Payable", productPrice, isTotal = true)

            Spacer(modifier = Modifier.height(30.dp))
        }

        // --- INTERACTIVE INDIA MAP LOCATION PICKER DIALOG ---
        if (showAddressMapPicker) {
            AddressMapLocationPickerDialog(
                onDismiss = { showAddressMapPicker = false },
                onAddressConfirmed = { newAddress ->
                    deliveryAddress = newAddress
                }
            )
        }
    }
}

@Composable
fun CheckoutPaymentOption(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) Color(0xFFFFF0F0) else Color(0xFFF5F5F5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isSelected) Color.Red else Color.DarkGray,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(selectedColor = Color.Red)
        )
    }
}

@Composable
fun CheckoutAmountRow(label: String, amount: String, isDiscount: Boolean = false, isTotal: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = if (isTotal) 14.sp else 12.sp,
            fontWeight = if (isTotal) FontWeight.Bold else FontWeight.Normal,
            color = if (isTotal) Color.Black else Color.Gray
        )
        Text(
            text = amount,
            fontSize = if (isTotal) 14.sp else 12.sp,
            fontWeight = if (isTotal) FontWeight.Bold else FontWeight.Bold,
            color = when {
                isTotal -> Color.Red
                isDiscount -> Color(0xFF2E7D32)
                else -> Color.Black
            }
        )
    }
}
