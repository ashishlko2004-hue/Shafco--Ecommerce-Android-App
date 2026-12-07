package com.example.shafco.ui.theme.theme

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.outlined.Verified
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

data class CustomerReviewData(
    val id: Int,
    val name: String,
    val date: String,
    val rating: Int,
    val comment: String,
    val isVerified: Boolean = true,
    val helpfulCount: Int,
    val imageRes: Int? = null
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewsScreen(
    onBackClick: () -> Unit = {}
) {
    var showWriteReviewDialog by remember { mutableStateOf(false) }
    var selectedFilterTab by remember { mutableIntStateOf(0) }
    val filterOptions = listOf("All Reviews", "5 Stars", "4 Stars", "With Photos", "With Videos")

    // Mock Customer Reviews Data
    val reviewsList = remember {
        mutableStateListOf(
            CustomerReviewData(
                id = 1,
                name = "Amina Al-Mansoor",
                date = "12 Oct 2024",
                rating = 5,
                comment = "Fabric is incredibly soft and comfortable for daily wear! Stitching quality is top notch. Highly recommended Shafco collection!",
                helpfulCount = 24,
                imageRes = R.drawable.topimage1
            ),
            CustomerReviewData(
                id = 2,
                name = "Fatima Zahrani",
                date = "10 Oct 2024",
                rating = 5,
                comment = "Perfect fit and color matched the picture 100%. Fast delivery as well. Will definitely order more colors!",
                helpfulCount = 18,
                imageRes = R.drawable.topimage2
            ),
            CustomerReviewData(
                id = 3,
                name = "Sarah Jenkins",
                date = "08 Oct 2024",
                rating = 4,
                comment = "Good quality material, lightweight and easy to style. Very satisfied with the packaging.",
                helpfulCount = 9,
                imageRes = R.drawable.topimage3
            ),
            CustomerReviewData(
                id = 4,
                name = "Mariam Binti Abdullah",
                date = "05 Oct 2024",
                rating = 5,
                comment = "Beautiful Burkha design! Breathable material and very comfortable for long hours.",
                helpfulCount = 14,
                imageRes = R.drawable.topimage4

            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Customer Reviews & Ratings",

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
                        onClick = { showWriteReviewDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Write a Review",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF8F9FA)),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- 1. RATING SUMMARY OVERVIEW CARD ---
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(3.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(end = 20.dp)
                        ) {
                            Text(
                                text = "4.9",
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                repeat(5) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = Color(0xFFFFB300),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                            Text(
                                text = "128 Ratings",
                                fontSize = 11.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        // Rating Breakdown Progress Bars
                        Column(modifier = Modifier.weight(1f)) {
                            RatingProgressBar(label = "5 Star", progress = 0.88f)
                            RatingProgressBar(label = "4 Star", progress = 0.08f)
                            RatingProgressBar(label = "3 Star", progress = 0.02f)
                            RatingProgressBar(label = "2 Star", progress = 0.01f)
                            RatingProgressBar(label = "1 Star", progress = 0.01f)
                        }
                    }
                }
            }

            // --- 2. FILTER TABS ---
            item {
                ScrollableTabRow(
                    selectedTabIndex = selectedFilterTab,
                    containerColor = Color.Transparent,
                    contentColor = Color.Red,
                    edgePadding = 0.dp,
                    divider = {}
                ) {
                    filterOptions.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedFilterTab == index,
                            onClick = { selectedFilterTab = index },
                            text = {
                                Text(
                                    text = title,
                                    fontSize = 12.sp,
                                    fontWeight = if (selectedFilterTab == index) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selectedFilterTab == index) Color.Red else Color.Gray
                                )
                            }
                        )
                    }
                }
            }

            // --- 3. REVIEWS LIST ---
            items(reviewsList) { review ->
                ReviewCardItem(review = review)
            }
        }

        // --- WRITE REVIEW DIALOG WITH PHOTO & VIDEO ATTACHMENTS ---
        if (showWriteReviewDialog) {
            WriteReviewDialogModal(
                onDismiss = { showWriteReviewDialog = false },
                onSubmit = { rating: Int, reviewText: String, photoUri: Uri?, videoUri: Uri? ->
                    showWriteReviewDialog = false
                    reviewsList.add(
                        0,
                        CustomerReviewData(
                            id = reviewsList.size + 1,
                            name = "Aisha Rahmani (You)",
                            date = "Just Now",
                            rating = rating,
                            comment = if (reviewText.isEmpty()) "Excellent product!" else reviewText,
                            helpfulCount = 0,
                            imageRes = R.drawable.topimage1
                        )
                    )
                }
            )
        }
    }
}

@Composable
fun RatingProgressBar(label: String, progress: Float) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 2.dp)
    ) {
        Text(text = label, fontSize = 10.sp, color = Color.Gray, modifier = Modifier.width(36.dp))
        Spacer(modifier = Modifier.width(6.dp))
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .weight(1f)
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = Color(0xFFFFB300),
            trackColor = Color(0xFFF0F0F0)
        )
    }
}

@Composable
fun ReviewCardItem(review: CustomerReviewData) {
    var helpfulCount by remember { mutableIntStateOf(review.helpfulCount) }
    var isLiked by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFFF0F0)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = review.name.take(1),
                            fontWeight = FontWeight.Bold,
                            color = Color.Red,
                            fontSize = 15.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = review.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = Color.Black
                            )
                            if (review.isVerified) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Outlined.Verified,
                                    contentDescription = "Verified",
                                    tint = Color(0xFF2E7D32),
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                        Text(
                            text = review.date,
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    }
                }

                // Stars Display
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    repeat(5) { i ->
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (i < review.rating) Color(0xFFFFB300) else Color.LightGray,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = review.comment,
                fontSize = 12.sp,
                color = Color.DarkGray,
                lineHeight = 18.sp
            )

            if (review.imageRes != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Image(
                    painter = painterResource(id = review.imageRes),
                    contentDescription = "Customer Review Image",
                    modifier = Modifier
                        .size(75.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Helpful Like Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = {
                        isLiked = !isLiked
                        helpfulCount += if (isLiked) 1 else -1
                    },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ThumbUp,
                        contentDescription = "Helpful",
                        tint = if (isLiked) Color.Red else Color.Gray,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Helpful ($helpfulCount)",
                        fontSize = 11.sp,
                        color = if (isLiked) Color.Red else Color.Gray
                    )
                }
            }
        }
    }
}
