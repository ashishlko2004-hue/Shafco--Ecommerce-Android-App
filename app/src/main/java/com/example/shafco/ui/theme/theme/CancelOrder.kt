package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.ui.theme.Urbanist

@Composable
fun CancelOrder(
    onBackClick: () -> Unit = {},
    onCancelConfirmClick: () -> Unit = {}
) {
    var selectedReason by remember { mutableStateOf("") }
    var expandedReasonMenu by remember { mutableStateOf(false) }
    var descriptionText by remember { mutableStateOf("") }

    val reasonOptions = listOf(
        "Ordered by mistake",
        "Wants to change size/color",
        "Item won't arrive on time",
        "Found a better price elsewhere",
        "Other reason"
    )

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
                        text = "Cancel Order",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        },
        bottomBar = {
            // --- BOTTOM RED CANCEL ORDER BUTTON ROW ---
            Surface(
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
                        onClick = onCancelConfirmClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "Cancel Order",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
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
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start

        ) {
            Text(
                text = "Cancel Order",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center

            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Are you sure you want to cancel this order?",
                fontSize = 15.sp,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(28.dp))

            // --- 1. REASON TITLE ---
            Text(
                text = "Reason",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            // --- 2. REASON BOX (WITH PLACEHOLDER & DROPDOWN) ---
            Box(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .background(Color(0xFFFAFAFA), shape = RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFE0E0E0), shape = RoundedCornerShape(10.dp))
                        .clickable { expandedReasonMenu = true }
                        .padding(horizontal = 16.dp) ,
                    contentAlignment = Alignment.CenterStart
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (selectedReason.isEmpty()) "Select Reason" else selectedReason,
                            fontSize = 14.sp,
                            color = if (selectedReason.isEmpty()) Color.LightGray else Color.Black
                        )
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Select Reason",
                            tint = Color.Gray
                        )
                    }
                }

                DropdownMenu(
                    expanded = expandedReasonMenu,
                    onDismissRequest = { expandedReasonMenu = false },
                    modifier = Modifier
                        .fillMaxWidth(0.88f)
                        .background(Color.White)
                ) {
                    reasonOptions.forEach { reason ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = reason,
                                    fontSize = 14.sp,
                                    color = Color.Black
                                )
                            },
                            onClick = {
                                selectedReason = reason
                                expandedReasonMenu = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 3. DESCRIPTION TITLE ---
            Text(
                text = "Description",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            // --- 4. BIG DESCRIPTION BOX (WITH PLACEHOLDER) ---
            OutlinedTextField(
                value = descriptionText,
                onValueChange = { descriptionText = it },
                placeholder = {
                    Text(
                        text = "Enter Description",
                        fontSize = 14.sp,
                        color = Color.LightGray
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFFAFAFA),
                    unfocusedContainerColor = Color(0xFFFAFAFA),
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                ),
                maxLines = 5
            )

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
