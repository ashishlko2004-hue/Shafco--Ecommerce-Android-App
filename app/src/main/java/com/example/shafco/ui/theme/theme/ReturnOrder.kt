package com.example.shafco.ui.theme.theme

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.AssignmentReturn
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shafco.R
import com.example.shafco.ui.theme.Urbanist

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReturnOrder(
    orderId: String = "#SHF-982341",
    productName: String = "Hijab Instant Marsha Casual",
    productPrice: String = "Rp 250.55",
    onBackClick: () -> Unit = {},
    onReturnSubmitClick: () -> Unit = {}
) {
    var selectedReason by remember { mutableStateOf("") }
    var expandedReasonMenu by remember { mutableStateOf(false) }
    var selectedResolution by remember { mutableIntStateOf(1) } // 1: Refund, 2: Replacement/Exchange
    var descriptionText by remember { mutableStateOf("") }
    var selectedProofUri by remember { mutableStateOf<Uri?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedProofUri = uri
    }

    val returnReasons = listOf(
        "Item damaged or defective",
        "Size / Fit issue",
        "Item different from description",
        "Wrong item delivered",
        "Quality not as expected",
        "Other reason"
    )

    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Request Return / Refund",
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
                        onClick = onReturnSubmitClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "Submit Return Request 🔄",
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
            // --- 1. ORDER ITEM SUMMARY CARD ---
            Text("Item to Return", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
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
                        painter = painterResource(id = R.drawable.orderdetailsimage),
                        contentDescription = productName,
                        modifier = Modifier
                            .size(70.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Order ID: $orderId", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                        Text(productName, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black, modifier = Modifier.padding(top = 2.dp))
                        Text(productPrice, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Red, modifier = Modifier.padding(top = 2.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 2. SELECT REASON FOR RETURN ---
            Text("Reason for Return", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .background(Color(0xFFFAFAFA), shape = RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFFE0E0E0), shape = RoundedCornerShape(10.dp))
                        .clickable { expandedReasonMenu = true }
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (selectedReason.isEmpty()) "Select Reason for Return" else selectedReason,
                            fontSize = 13.sp,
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
                        .fillMaxWidth(0.90f)
                        .background(Color.White)
                ) {
                    returnReasons.forEach { reason ->
                        DropdownMenuItem(
                            text = { Text(reason, fontSize = 13.sp, color = Color.Black) },
                            onClick = {
                                selectedReason = reason
                                expandedReasonMenu = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 3. RETURN RESOLUTION PREFERENCE ---
            Text("Preferred Resolution", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Refund Option Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedResolution = 1 },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = if (selectedResolution == 1) Color(0xFFFFF0F0) else Color(0xFFFAFAFA)),
                    border = BorderStroke(1.dp, if (selectedResolution == 1) Color.Red else Color.LightGray)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.AssignmentReturn,
                            contentDescription = "Refund",
                            tint = if (selectedResolution == 1) Color.Red else Color.DarkGray,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Full Refund", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("Return to Original Payment", fontSize = 10.sp, color = Color.Gray, textAlign = TextAlign.Center)
                    }
                }

                // Replacement Option Card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedResolution = 2 },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = if (selectedResolution == 2) Color(0xFFFFF0F0) else Color(0xFFFAFAFA)),
                    border = BorderStroke(1.dp, if (selectedResolution == 2) Color.Red else Color.LightGray)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocalShipping,
                            contentDescription = "Replacement",
                            tint = if (selectedResolution == 2) Color.Red else Color.DarkGray,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Item Replacement", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("Exchange for New Item", fontSize = 10.sp, color = Color.Gray, textAlign = TextAlign.Center)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 4. ATTACH PROOF PHOTO ---
            Text("Upload Photo Proof (Optional)", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = { photoPickerLauncher.launch("image/*") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, if (selectedProofUri != null) Color(0xFF2E7D32) else Color.LightGray)
            ) {
                Icon(
                    imageVector = Icons.Default.AddPhotoAlternate,
                    contentDescription = "Add Photo",
                    tint = if (selectedProofUri != null) Color(0xFF2E7D32) else Color.DarkGray,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (selectedProofUri != null) "Proof Photo Attached ✓" else "Upload Item Photo / Proof",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (selectedProofUri != null) Color(0xFF2E7D32) else Color.DarkGray
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- 5. DETAILED EXPLANATION TEXT FIELD ---
            Text("Additional Description", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = descriptionText,
                onValueChange = { descriptionText = it },
                placeholder = { Text("Please describe the issue with the item...", fontSize = 13.sp, color = Color.LightGray) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFFAFAFA),
                    unfocusedContainerColor = Color(0xFFFAFAFA),
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.LightGray
                ),
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
