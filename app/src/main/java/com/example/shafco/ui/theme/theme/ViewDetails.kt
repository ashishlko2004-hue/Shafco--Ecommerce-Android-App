package com.example.shafco.ui.theme.theme

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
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
fun ViewDetails(
    onBackClick: () -> Unit = {},
    onCancelOrderClick: () -> Unit = {},
    onReviewsClick: () -> Unit = {},
    onReturnOrderClick: () -> Unit = {}
) {
    var showReviewDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Order Details",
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // --- 1. Order ID & Status Banner ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                border = BorderStroke(1.dp, Color(0xFFC8E6C9))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Delivered",
                        tint = Color(0xFF2E7D32),
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Order ID: #SHF-982341", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
                        Text("Delivered on 12 Oct 2024", fontSize = 12.sp, color = Color(0xFF2E7D32), fontWeight = FontWeight.Medium)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- 2. Order Tracking Timeline ---
            Text("Order Tracking Timeline", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(12.dp))

            TimelineStep(title = "Order Placed", time = "10 Oct, 09:30 AM", isCompleted = true, isLast = false)
            TimelineStep(title = "Packed & Verified", time = "10 Oct, 02:15 PM", isCompleted = true, isLast = false)
            TimelineStep(title = "Out for Delivery", time = "12 Oct, 08:00 AM", isCompleted = true, isLast = false)
            TimelineStep(title = "Delivered", time = "12 Oct, 02:45 PM", isCompleted = true, isCurrent = true, isLast = true)

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(16.dp))

            // --- 3. Product Details ---
            Text("Items Ordered", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                border = BorderStroke(0.5.dp, Color.LightGray)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.orderdetailsimage),
                            contentDescription = "Order Details Product",
                            modifier = Modifier
                                .size(75.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Hijab Instant Marsha", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
                            Text("Color: Dusty Pink | Size: All Size", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(vertical = 2.dp))
                            Text("Qty: 1", fontSize = 12.sp, color = Color.DarkGray)
                            Text("Rp 250.55", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Red, modifier = Modifier.padding(top = 4.dp))
                        }
                    }

                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 10.dp))

                    // Review Action Buttons inside Card
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onReviewsClick,
                            shape = RoundedCornerShape(6.dp),
                            border = BorderStroke(1.dp, Color.DarkGray),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text("See All Reviews (4.9 ★)", fontSize = 11.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                        }

                        Button(
                            onClick = { showReviewDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                            shape = RoundedCornerShape(6.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp)
                        ) {
                            Text("Write a Review ★", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(16.dp))

            // --- 4. Shipping Address ---
            Text("Shipping Address", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Aisha Rahmani (+62 812 3456 7890)", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Color.Black)
            Text("Jl. Jend. Sudirman No. 45, Jakarta Pusat, DKI Jakarta, 10220", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(16.dp))

            // --- 5. Payment Summary ---
            Text("Payment Summary", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(10.dp))
            PaymentSummaryRow("Subtotal", "Rp 250.55")
            PaymentSummaryRow("Shipping Fee", "Rp 15.000")
            PaymentSummaryRow("Discount", "-Rp 10.000", isDiscount = true)
            HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray, modifier = Modifier.padding(vertical = 8.dp))
            PaymentSummaryRow("Total Amount", "Rp 255.55", isTotal = true)

            Spacer(modifier = Modifier.height(24.dp))

            // --- 6. ACTION BUTTONS: RETURN ITEM OR CANCEL ORDER ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onReturnOrderClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(45.dp),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color.Red)
                ) {
                    Text("Return Item 🔄", fontSize = 12.sp, color = Color.Red, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = onCancelOrderClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(45.dp),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text("Cancel Order", fontSize = 12.sp, color = Color.DarkGray, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }

        // --- WRITE REVIEW DIALOG WITH PHOTO & VIDEO ATTACHMENTS ---
        if (showReviewDialog) {
            WriteReviewDialogModal(
                onDismiss = { showReviewDialog = false },
                onSubmit = { rating: Int, reviewText: String, photoUri: Uri?, videoUri: Uri? ->
                    showReviewDialog = false
                }
            )
        }
    }
}

@Composable
fun WriteReviewDialogModal(
    onDismiss: () -> Unit,
    onSubmit: (rating: Int, reviewText: String, photoUri: Uri?, videoUri: Uri?) -> Unit
) {
    var rating by remember { mutableIntStateOf(5) }
    var reviewText by remember { mutableStateOf("") }
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    var videoUri by remember { mutableStateOf<Uri?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> photoUri = uri }

    val videoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> videoUri = uri }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Write a Product Review ★", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Select Rating", fontSize = 12.sp, color = Color.Gray)
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    (1..5).forEach { star ->
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "$star Star",
                            tint = if (star <= rating) Color(0xFFFFB300) else Color.LightGray,
                            modifier = Modifier
                                .size(28.dp)
                                .clickable { rating = star }
                        )
                    }
                }

                OutlinedTextField(
                    value = reviewText,
                    onValueChange = { reviewText = it },
                    placeholder = { Text("Write your honest feedback...", fontSize = 12.sp) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    shape = RoundedCornerShape(8.dp)
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { photoPickerLauncher.launch("image/*") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (photoUri != null) "Photo Added ✓" else "Add Photo", fontSize = 11.sp)
                    }
                    OutlinedButton(
                        onClick = { videoPickerLauncher.launch("video/*") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (videoUri != null) "Video Added ✓" else "Add Video", fontSize = 11.sp)
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSubmit(rating, reviewText, photoUri, videoUri) },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Submit Review", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color.Gray)
            }
        }
    )
}

@Composable
fun TimelineStep(
    title: String,
    time: String,
    isCompleted: Boolean,
    isCurrent: Boolean = false,
    isLast: Boolean
) {
    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(24.dp)) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            isCompleted -> Color.Red
                            isCurrent -> Color(0xFFFF9800)
                            else -> Color.LightGray
                        }
                    )
            )
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(if (isCompleted) Color.Red else Color.LightGray)
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.Black)
            Text(time, fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
        }
    }
}

@Composable
fun PaymentSummaryRow(label: String, amount: String, isDiscount: Boolean = false, isTotal: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            fontSize = if (isTotal) 14.sp else 12.sp,
            fontWeight = if (isTotal) FontWeight.Bold else FontWeight.Normal,
            color = if (isTotal) Color.Black else Color.Gray
        )
        Text(
            amount,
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
