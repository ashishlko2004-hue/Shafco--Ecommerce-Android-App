package com.example.shafco.ui.theme.theme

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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.ui.theme.Urbanist

data class PaymentCardItem(
    val id: Int,
    val cardHolder: String,
    val cardNumber: String,
    val expiry: String,
    val cardType: String,
    val isDefault: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentMethod(
    onBackClick: () -> Unit = {}
) {
    var selectedPaymentOption by remember { mutableIntStateOf(1) } // 1 for Visa Card, 2 for Mastercard, 3 for COD, 4 for Wallet

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Saved Payment Methods",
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
                        onClick = onBackClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "Save & Continue",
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
            Text(
                text = "Credit / Debit Cards",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // --- 1. VISA CREDIT CARD WIDGET ---
            CreditCardWidget(
                cardHolder = "Jenny Wilson",
                cardNumber = "**** **** **** 4821",
                expiry = "09/27",
                cardType = "VISA",
                gradientColors = listOf(Color(0xFF1E3C72), Color(0xFF2A5298)),
                isSelected = selectedPaymentOption == 1,
                onClick = { selectedPaymentOption = 1 }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // --- 2. MASTERCARD CREDIT CARD WIDGET ---
            CreditCardWidget(
                cardHolder = "Jenny Wilson",
                cardNumber = "**** **** **** 8109",
                expiry = "12/28",
                cardType = "MASTERCARD",
                gradientColors = listOf(Color(0xFFD31027), Color(0xFFEA384D)),
                isSelected = selectedPaymentOption == 2,
                onClick = { selectedPaymentOption = 2 }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Add New Card Button
            OutlinedButton(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(45.dp),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, Color.Red)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.Red, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Add New Card", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Red)
            }

            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(20.dp))

            // --- 3. DIGITAL WALLETS & OTHER PAYMENT OPTIONS ---
            Text(
                text = "Other Payment Methods",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            PaymentOptionRow(
                icon = Icons.Default.Payments,
                title = "Cash on Delivery (COD)",
                subtitle = "Pay in cash when order is delivered",
                isSelected = selectedPaymentOption == 3,
                onClick = { selectedPaymentOption = 3 }
            )
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 10.dp))

            PaymentOptionRow(
                icon = Icons.Default.QrCode,
                title = "UPI / QR Payment",
                subtitle = "Instant payment via Google Pay, PhonePe, Paytm",
                isSelected = selectedPaymentOption == 4,
                onClick = { selectedPaymentOption = 4 }
            )

            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 10.dp))

            PaymentOptionRow(
                icon = Icons.Default.CreditCard,
                title = "Net Banking",
                subtitle = "Pay directly using all major bank accounts",
                isSelected = selectedPaymentOption == 5,
                onClick = { selectedPaymentOption = 5 }
            )
            Spacer(modifier = Modifier.height(30.dp))

        }
    }
}

@Composable
fun CreditCardWidget(
    cardHolder: String,
    cardNumber: String,
    expiry: String,
    cardType: String,
    gradientColors: List<Color>,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        border = if (isSelected) BorderStroke(2.5.dp, Color.Red) else null,
        elevation = CardDefaults.cardElevation(if (isSelected) 8.dp else 3.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(gradientColors))
                .padding(18.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            )  {
                // Top Row: Chip + Card Type Logo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Gold Chip Simulation
                    Box(
                        modifier = Modifier
                            .size(38.dp, 28.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFFFFD700))
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = cardType,
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp
                        )
                        if (isSelected) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Selected",
                                tint = Color.Green,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                // Card Number
                Text(
                    text = cardNumber,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                // Bottom Row: Holder & Expiry
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("CARD HOLDER", color = Color.White.copy(alpha = 0.7f), fontSize = 9.sp)
                        Text(cardHolder, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text("EXPIRES", color = Color.White.copy(alpha = 0.7f), fontSize = 9.sp)
                        Text(expiry, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun PaymentOptionRow(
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
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) Color(0xFFFFF0F0) else Color(0xFFF5F5F5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isSelected) Color.Red else Color.DarkGray,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = title,
                    fontSize = 14.sp,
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
